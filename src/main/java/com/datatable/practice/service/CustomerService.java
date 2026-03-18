package com.datatable.practice.service;

import com.datatable.practice.dto.CustomerDto;
import com.datatable.practice.entities.Customer;

import java.util.List;

public interface CustomerService {
    CustomerDto createCustomer(CustomerDto customerDto);
    CustomerDto updateCustomer(Long id, CustomerDto customerDTO);
    CustomerDto getCustomerById(Long id);
    CustomerDto getCustomerByPhone(String phone);
    List<CustomerDto> getAllCustomers();
    List<CustomerDto> searchCustomers(String searchTerm);
    List<Customer> findByPhoneContaining(String phone);
    void deleteCustomer(Long id);
    boolean existsByPhone(String phone);
    boolean existsByEmail(String email);
}
