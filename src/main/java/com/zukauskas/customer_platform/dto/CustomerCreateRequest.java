package com.zukauskas.customer_platform.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerCreateRequest {
    
    private String name;
    
    private String email;
    
    private String phoneNumber;
}
