package com.zukauskas.customer_platform.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {

    private long id;
    
    private String name;

    private String email;

    private String phoneNumber;
}
