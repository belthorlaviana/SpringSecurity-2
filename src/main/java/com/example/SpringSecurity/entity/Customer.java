package com.example.SpringSecurity.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
@Document(collection = "customers")
public class Customer {
    @Id
    private String id;
    
    private String name;
    
    private String contact;
    
    private String purchaseHistory;

}
