package com.zukauskas.customer_platform.service;

import com.zukauskas.customer_platform.dto.CustomerCreateRequest;
import com.zukauskas.customer_platform.dto.CustomerResponse;
import com.zukauskas.customer_platform.dto.CustomerUpdateRequest;
import com.zukauskas.customer_platform.entity.Customer;
import com.zukauskas.customer_platform.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {
    
    private final CustomerRepository customerRepository;
    
    public CustomerResponse createCustomer(CustomerCreateRequest request) {
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Customer with email " + request.getEmail() + " already exists");
        }
        // Create Entity from DTO
        Customer customer = new Customer();
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNumber(request.getPhoneNumber());

        // Save to database (triggers @PrePersist for timestamps)
        Customer savedCustomer = customerRepository.save(customer);

        // Return created data as DTO
        return new CustomerResponse(
                savedCustomer.getId(),
                savedCustomer.getName(),
                savedCustomer.getEmail(),
                savedCustomer.getPhoneNumber()
        );
    }
    
    public List<CustomerResponse> getAllCustomers() {
        List<Customer> customerList = customerRepository.findAll();
        int size = customerList.size();
        List<CustomerResponse> customers = new ArrayList<>(size);

        for (Customer customer : customerList){
            customers.add(new CustomerResponse(
                    customer.getId(),
                    customer.getName(),
                    customer.getEmail(),
                    customer.getPhoneNumber()
            ));
        }
        return customers;
    }
    
    public Optional<CustomerResponse> getCustomerById(Long id) {
        return customerRepository.findById(id).map(customer -> new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhoneNumber()
        ));

    }
    
    public CustomerResponse updateCustomer(Long id, CustomerUpdateRequest request) {
        Customer customer = findCustomer(id);

        // Update Entity from DTO
        customer.setName(request.getName());
        customer.setEmail(request.getEmail());
        customer.setPhoneNumber(request.getPhoneNumber());

        // Save to database (triggers @PreUpdate for timestamps)
        customerRepository.save(customer);

        // Return updated data as DTO
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhoneNumber()
        );
    }
    
    public void deleteCustomer(Long id) {
        Customer customer = findCustomer(id);
        customerRepository.delete(customer);
    }

    private Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }
}
