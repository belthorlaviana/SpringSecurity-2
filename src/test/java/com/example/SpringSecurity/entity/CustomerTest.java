package com.example.SpringSecurity.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

public class CustomerTest {

	@Test
	public void testGettersAndSetters() {
		Customer customer = new Customer();
		customer.setId("1");
		customer.setName("John Doe");
		customer.setContact("123-456-7890");
		customer.setPurchaseHistory("Some purchase history");

		assertEquals("1", customer.getId());
		assertEquals("John Doe", customer.getName());
		assertEquals("123-456-7890", customer.getContact());
		assertEquals("Some purchase history", customer.getPurchaseHistory());
	}

	@Test
	public void testAllArgsConstructor() {
		Customer customer = new Customer("1", "John Doe", "123-456-7890",
		        "Some purchase history");

		assertEquals("1", customer.getId());
		assertEquals("John Doe", customer.getName());
		assertEquals("123-456-7890", customer.getContact());
		assertEquals("Some purchase history", customer.getPurchaseHistory());
	}

	@Test
	public void testNoArgsConstructor() {
		Customer customer = new Customer();

		assertNull(customer.getId());
		assertNull(customer.getName());
		assertNull(customer.getContact());
		assertNull(customer.getPurchaseHistory());
	}

	@Test
	public void testEqualsAndHashCode() {
		Customer customer1 = new Customer("1", "John Doe", "123-456-7890",
		        "Some purchase history");
		Customer customer2 = new Customer("1", "John Doe", "123-456-7890",
		        "Some purchase history");

		assertEquals(customer1, customer2);
		assertEquals(customer1.hashCode(), customer2.hashCode());
	}

	@Test
	public void testEqualsAndHashCode3() {
		Customer customer1 = new Customer("1", "John Doe", "123-456-7890",
		        "Some purchase history");
		Customer customer2 = new Customer("1", "John Doe", "123-456-7890",
		        "Some purchase history");
		Customer customer3 = new Customer("2", "Jane Doe", "123-456-7891",
		        "Another purchase history");

		// Test: Same object
		assertEquals(customer1, customer1);
		assertEquals(customer1.hashCode(), customer1.hashCode());

		// Test: Same values, should be equal
		assertEquals(customer1, customer2);
		assertEquals(customer1.hashCode(), customer2.hashCode());

		// Test: Different values, should not be equal
		assertNotEquals(customer1, customer3);
		assertNotEquals(customer1.hashCode(), customer3.hashCode());

		// Test: Different types, should not be equal
		assertNotEquals(customer1, "Some String");

		// Test: Null comparison, should not be equal
		assertNotEquals(customer1, null);

		// Test: Customer with all fields null except ID
		Customer nullFieldsCustomer = new Customer("1", null, null, null);
		assertNotEquals(customer1, nullFieldsCustomer);

		// Test: Customer with same ID but different fields
		Customer differentFieldCustomer = new Customer("1", "John Smith", "987-654-3210",
		        "Different history");
		assertNotEquals(customer1, differentFieldCustomer);
	}

	@Test
	public void testToString() {
		Customer customer = new Customer("1", "John Doe", "123-456-7890",
		        "Some purchase history");
		String expectedToString = "Customer(id=1, name=John Doe, contact=123-456-7890, purchaseHistory=Some purchase history)";

		assertEquals(expectedToString, customer.toString());
	}
}