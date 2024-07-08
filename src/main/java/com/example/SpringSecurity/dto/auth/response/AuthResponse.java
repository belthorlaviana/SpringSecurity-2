package com.example.SpringSecurity.dto.auth.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The Class AuthResponse.
 */
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class AuthResponse {

	/** The token. */
	String token;
}
