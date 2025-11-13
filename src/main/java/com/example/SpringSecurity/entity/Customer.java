package com.example.SpringSecurity.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The Class Customer.
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Document(collection = "customers")
public class Customer {

	/** The id. */
	@Id
	private String id;

	/** The name. */
	@Indexed(unique = true)
	private String name;

	/** The contact. */
	private String contact;

	/** The purchase history. */
	private String purchaseHistory;

}
