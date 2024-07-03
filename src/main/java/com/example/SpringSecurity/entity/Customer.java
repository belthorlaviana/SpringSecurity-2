package com.example.SpringSecurity.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * The Class Customer.
 */
@AllArgsConstructor
@Data
@Document(collection = "customers")
public class Customer {

	/** The id. */
	@Id
	private String id;

	/** The name. */
	private String name;

	/** The contact. */
	private String contact;

	/** The purchase history. */
	private String purchaseHistory;

}
