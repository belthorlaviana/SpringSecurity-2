package com.example.SpringSecurity.dto.auth.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The Class LoginRequest.
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class LoginRequest {

	/** The username. */
	private String username;

	/** The password. */
	private String password;
}
