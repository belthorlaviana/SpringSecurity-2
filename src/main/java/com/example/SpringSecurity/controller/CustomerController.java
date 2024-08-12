package com.example.SpringSecurity.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringSecurity.entity.Customer;
import com.example.SpringSecurity.exceptions.CustomerNotFoundException;
import com.example.SpringSecurity.service.CustomerService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomerController.
 */
@RestController
@RequestMapping("/customers")
public class CustomerController {

	/** The customer service. */
	@Autowired
	private CustomerService customerService;

	/**
	 * Gets the all customers.
	 *
	 * @return the all customers
	 */
	@GetMapping
	public ResponseEntity<List<Customer>> getAllCustomers() {
		List<Customer> customers = customerService.getAllCustomers();
		
		return ResponseEntity.ok(customers);
	}

	/**
	 * Gets the customer by id.
	 *
	 * @param id the id
	 * @return the customer by id
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Customer> getCustomerById(@PathVariable String id) {
		Optional<Customer> customer = customerService.getCustomerById(id);
		
		return customer.map(ResponseEntity::ok)
		               .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
		                                              .build());
	}

	// 4 WAYS TO MAKE THE RESPONSE

	/**
	 * Gets the customer by name.
	 *
	 * @param name the name
	 * @return the customer by name
	 */
	// WAY 1
	@GetMapping("/name/{name}")
	public ResponseEntity<Customer> getCustomerByName(@PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		
		return customer.map(ResponseEntity::ok)
		               .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
		                                              .build());
	}

	/**
	 * Gets the customer by name with exception.
	 *
	 * @param name the name
	 * @return the customer by name with exception
	 */
	// EXTRA WAY WITH GlobalExceptionHandler, VISIT THIS CLASS TO SEE THE EXPLAIN
	@GetMapping("/name404/{name}")
	public ResponseEntity<Customer> getCustomerByName_with_exception(
	        @PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		
		return customer.map(ResponseEntity::ok)
		               .orElseThrow(() -> new CustomerNotFoundException(
		                       "User not found with name: " + name));
	}

	/**
	 * Gets the customer by name way 2.
	 *
	 * @param name the name
	 * @return the customer by name way 2
	 */
	// WAY 2
	@GetMapping("/name2/{name}")
	public ResponseEntity<Object> getCustomerByName_way_2(@PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		
		return customer.map(c -> new ResponseEntity<Object>(c, HttpStatus.OK))
		               .orElseGet(() -> new ResponseEntity<Object>("user not found", HttpStatus.NOT_FOUND));
	}

	/**
	 * Gets the customer by name way 3.
	 *
	 * @param name the name
	 * @return the customer by name way 3
	 */
	// WAY 3
	@GetMapping("/name3/{name}")
	public ResponseEntity<Customer> getCustomerByName_way_3(@PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		if (customer.isPresent()) {
			
			return ResponseEntity.ok(customer.get());
		} else {
			
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

	/**
	 * Gets the customer by name way 4.
	 *
	 * @param name the name
	 * @return the customer by name way 4
	 */
	// WAY4
	@GetMapping("/name4/{name}")
	public ResponseEntity<Customer> getCustomerByName_way_4(@PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		if (customer.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(customer.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

	/**
	 * insert customer.
	 *
	 * @param customer the customer
	 * @return the response entity
	 */
	@PostMapping("/insert")
	public ResponseEntity<Customer> crearCustomer(@RequestBody Customer customer) {
		Customer nuevoCustomer = customerService.insertCustomer(customer);
		
		return new ResponseEntity<>(nuevoCustomer, HttpStatus.CREATED);
	}

}