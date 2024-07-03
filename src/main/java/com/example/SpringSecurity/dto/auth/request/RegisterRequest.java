package com.example.SpringSecurity.dto.auth.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The Class RegisterRequest.
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class RegisterRequest {

	/** The username. */
	private String username;

	/** The password. */
	private String password;

	/** The first name. */
	private String firstName;

	/** The last name. */
	private String lastName;

	/** The country. */
	private String country;
}
