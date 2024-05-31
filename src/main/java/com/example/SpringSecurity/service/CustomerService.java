package com.example.SpringSecurity.service;

import java.util.List;
import java.util.Optional;

import com.example.SpringSecurity.entity.Customer;

public interface CustomerService {

	Optional<Customer> getCustomerByName(String name);
		
	Optional<Customer> getCustomerById(String id);
	
	List<Customer> getAllCustomers();
}
