package com.example.SpringSecurity.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.entity.Customer;
import com.example.SpringSecurity.repository.CustomerRepository;
import com.mongodb.DuplicateKeyException;

/**
 * The Class CustomerServiceImpl.
 */
@Service
public class CustomerServiceImpl implements CustomerService {

	/** The customer repository. */
	@Autowired
	private CustomerRepository customerRepository;

	/**
	 * Gets the customer by name.
	 *
	 * @param name the name
	 * @return the customer by name
	 */
	@Override
	public Optional<Customer> getCustomerByName(String name) {

		return customerRepository.getCustomerByName(name);
	}

	/**
	 * Gets the customer by id.
	 *
	 * @param id the id
	 * @return the customer by id
	 */
	@Override
	public Optional<Customer> getCustomerById(String id) {

		return customerRepository.getCustomerById(id);
	}

	/**
	 * Gets the all customers.
	 *
	 * @return the all customers
	 */
	@Override
	public List<Customer> getAllCustomers() {

		return customerRepository.findAll();
	}

	/**
	 * Insert customer.
	 *
	 * @param customer the customer
	 * @return the customer
	 */
	public Customer insertCustomer(Customer customer) {
        try {
            return customerRepository.save(customer);
        } catch (DuplicateKeyException e) {
            // Se lanza si ya existe un cliente con el mismo nombre
            throw new IllegalArgumentException(
                "Ya existe un cliente con el nombre: " + customer.getName());
        }
    }

}
