package com.example.SpringSecurity.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.SpringSecurity.entity.Customer;
import com.example.SpringSecurity.repository.CustomerRepository;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceImplTest {

	@Mock
	private CustomerRepository customerRepository;

	@InjectMocks
	private CustomerServiceImpl customerServiceImpl;
	

	private Customer customer1, customer2, customer3;

	@BeforeEach
	void initTest() {
		customer1 = new Customer();
		customer1.setId("1");
		customer1.setName("John Doe");
		customer1.setContact("johnDoe@gmail.com");

		customer2 = new Customer();
		customer2.setId("2");
		customer2.setName("vins laviana");
		customer2.setContact("vins@gmail.com");

		customer3 = new Customer();
		customer3.setId("3");
		customer3.setName("pepito");
		customer3.setContact("pepito@gmail.com");
	}

	@Test
	@DisplayName("*getCustomerByNameTest***get customer filter by name")
	void getCustomerByNameTest() {
		//simulation
		when(customerRepository.getCustomerByName(anyString())).thenReturn(Optional.of(customer1));
		//service call
		Optional<Customer> customerResponse=customerServiceImpl.getCustomerByName("John Doe");
		//assert
		assertAll("customer",
			    () -> assertTrue(customerResponse.isPresent(), "Customer should be present"),
			    () -> assertEquals("1", customerResponse.get().getId(), "ID should be 1"),
			    () -> assertEquals("John Doe", customerResponse.get().getName(), "Name should be John Doe")
			);
		//verify
        verify(customerRepository, times(1)).getCustomerByName("John Doe");
	}
	
	@Test
	@DisplayName("*getCustomerByIdTest***get customer filter by id")
	void getCustomerByIdTest() {
		//simulation
		when(customerRepository.getCustomerById(anyString())).thenReturn(Optional.of(customer2));
		//service call
		Optional<Customer> customerResponse=customerServiceImpl.getCustomerById("2");
		//assert
		assertAll("customer",
			    () -> assertTrue(customerResponse.isPresent(), "Customer should be present"),
			    () -> assertEquals("2", customerResponse.get().getId(), "ID should be 1"),
			    () -> assertEquals("vins laviana", customerResponse.get().getName(), "Name should be John Doe")
			);
		//verify
        verify(customerRepository, times(1)).getCustomerById("2");
	}
	
	@Test
	@DisplayName("*getAllCustomersTest***get all customers")
	void getAllCustomersTest() {
		//init list
		Customer[] customerArray = { customer1,customer2,customer3 };
		ArrayList<Customer> customerList = new ArrayList<>(List.of(customerArray));
		//simulation
		when(customerRepository.findAll()).thenReturn(customerList);
		//service call
		List<Customer> customerResponse=customerServiceImpl.getAllCustomers();
		//assert
		assertEquals(3, customerResponse.size(), "size should be 3");
		//verify
        verify(customerRepository, times(1)).findAll();
	}
	
	
	
	
}
