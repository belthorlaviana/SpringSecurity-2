package com.example.SpringSecurity.service;

import java.util.List;
import java.util.Optional;

import com.example.SpringSecurity.entity.Customer;

/**
 * The Interface CustomerService.
 */
public interface CustomerService {

	/**
	 * Gets the customer by name.
	 *
	 * @param name the name
	 * @return the customer by name
	 */
	Optional<Customer> getCustomerByName(String name);

	/**
	 * Gets the customer by id.
	 *
	 * @param id the id
	 * @return the customer by id
	 */
	Optional<Customer> getCustomerById(String id);

	/**
	 * Gets the all customers.
	 *
	 * @return the all customers
	 */
	List<Customer> getAllCustomers();

	/**
	 * Insert customer.
	 *
	 * @param customer the customer
	 * @return the customer
	 */
	Customer insertCustomer(Customer customer);
}
