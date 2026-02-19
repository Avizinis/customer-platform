package com.zukauskas.customer_platform.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerUpdateRequest {
    
    private String name;
    
    private String email;
    
    private String phoneNumber;
}
