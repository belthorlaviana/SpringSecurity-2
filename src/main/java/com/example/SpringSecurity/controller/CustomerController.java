package com.example.SpringSecurity.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringSecurity.entity.Customer;
import com.example.SpringSecurity.exceptions.CustomerNotFoundException;
import com.example.SpringSecurity.service.CustomerService;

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

	// FORMAS DE HACER LA RESPONSE
	/**
	 * Gets the customer by name.
	 *
	 * @param name the name
	 * @return the customer by name
	 */
	@GetMapping("/name/{name}")
	public ResponseEntity<Customer> getCustomerByName(@PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		return customer.map(ResponseEntity::ok)
		               .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
		                                              .build());
	}

	/**
	 * Esta forma es un ejemplo de como usar el GlobalExceptionHandler cuando no se encuentra el usuario filtrado por nombre
	 * en vez de devolver un codigo 200 con el body vacio lo que se hace es devolver un 404 todo gestionado por el GlobalExceptionHandler.
	 *
	 * @param name the name
	 * @return the customer by name con exception
	 */
	@GetMapping("/name404/{name}")
	public ResponseEntity<Customer> getCustomerByName_con_exception(
	        @PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		return customer.map(ResponseEntity::ok)
		               .orElseThrow(() -> new CustomerNotFoundException(
		                       "User not found with name: " + name));
	}

	/**
	 * Gets the customer by name forma 2.
	 *
	 * @param name the name
	 * @return the customer by name forma 2
	 */
	@GetMapping("/name2/{name}")
	public ResponseEntity<Customer> getCustomerByName_forma_2(@PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		return customer.map(c -> new ResponseEntity<>(c, HttpStatus.OK))
		               .orElseGet(() -> new ResponseEntity<>(null, HttpStatus.NOT_FOUND));
	}

	/**
	 * Gets the customer by name forma 3.
	 *
	 * @param name the name
	 * @return the customer by name forma 3
	 */
	@GetMapping("/name3/{name}")
	public ResponseEntity<Customer> getCustomerByName_forma_3(@PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		if (customer.isPresent()) {
			return ResponseEntity.ok(customer.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

	/**
	 * Gets the customer by name forma 4.
	 *
	 * @param name the name
	 * @return the customer by name forma 4
	 */
	@GetMapping("/name4/{name}")
	public ResponseEntity<Customer> getCustomerByName_forma_4(@PathVariable String name) {
		Optional<Customer> customer = customerService.getCustomerByName(name);
		if (customer.isPresent()) {
			return ResponseEntity.status(HttpStatus.OK).body(customer.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

}