package com.example.SpringSecurity.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class User {
    private Long id;
 
    private String username;
    
    private String email;
    
    private String password;
}
