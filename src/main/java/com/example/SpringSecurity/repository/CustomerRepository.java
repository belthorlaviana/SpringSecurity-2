package com.example.SpringSecurity.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringSecurity.entity.Customer;
import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends MongoRepository<Customer, String> {

	Optional<Customer> getCustomerByName(String name);

	Optional<Customer> getCustomerById(String id);

	List<Customer> findAll();
}
