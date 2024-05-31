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
import com.example.SpringSecurity.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }
    

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable String id) {
        Optional<Customer> customer = customerService.getCustomerById(id);
        return customer.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    //FORMAS DE HACER LA RESPONSE
    //forma 1 con map
    @GetMapping("/name/{name}")
    public ResponseEntity<Customer> getCustomerByName(@PathVariable String name) {
        Optional<Customer> customer = customerService.getCustomerByName(name);
        return customer.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    
    //forma 2 con map
    @GetMapping("/name2/{name}")
    public ResponseEntity<Customer> getCustomerByName_forma_2(@PathVariable String name) {
        Optional<Customer> customer = customerService.getCustomerByName(name);
        return customer
            .map(c -> new ResponseEntity<>(c, HttpStatus.OK))
            .orElseGet(() -> new ResponseEntity<>(null, HttpStatus.NOT_FOUND));
    }
    
    //forma 3 clasica
    @GetMapping("/name3/{name}")
    public ResponseEntity<Customer> getCustomerByName_forma_3(@PathVariable String name) {
        Optional<Customer> customer = customerService.getCustomerByName(name);
        if (customer.isPresent()) {
            return ResponseEntity.ok(customer.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    //forma 4 clasica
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