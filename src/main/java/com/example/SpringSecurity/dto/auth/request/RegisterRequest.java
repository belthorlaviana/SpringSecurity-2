package com.example.SpringSecurity.dto.auth.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class RegisterRequest {

    private String username;
    
    private String password;
    
    private String firstName;
    
    private String lastName;
    
    private String country;
}
