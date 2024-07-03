package com.example.SpringSecurity.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringSecurity.entity.Customer;
import java.util.List;
import java.util.Optional;

/**
 * The Interface CustomerRepository.
 */
@Repository
public interface CustomerRepository extends MongoRepository<Customer, String> {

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
	 * Find all.
	 *
	 * @return the list
	 */
	List<Customer> findAll();
}
