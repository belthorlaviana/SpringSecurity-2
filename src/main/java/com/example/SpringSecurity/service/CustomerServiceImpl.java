package com.example.SpringSecurity.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringSecurity.entity.Customer;
import com.example.SpringSecurity.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {
	
	
    @Autowired
    private CustomerRepository customerRepository;
	

	@Override
	public Optional<Customer> getCustomerByName(String name) {
		
		return customerRepository.getCustomerByName(name);
	}

	@Override
	public Optional<Customer> getCustomerById(String id) {

		return customerRepository.getCustomerById(id);
	}

	@Override
	public List<Customer> getAllCustomers() {

		return customerRepository.findAll();
	}

}
