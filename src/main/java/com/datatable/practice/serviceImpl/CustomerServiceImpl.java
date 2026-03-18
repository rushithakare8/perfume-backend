package com.datatable.practice.serviceImpl;

import com.datatable.practice.dao.CustomerRepository;
import com.datatable.practice.dto.CustomerDto;
import com.datatable.practice.entities.Customer;
import com.datatable.practice.exception.ResourceNotFoundException;
import com.datatable.practice.service.CustomerService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.io.Serial;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    @Transactional
    public CustomerDto createCustomer(CustomerDto CustomerDto) {
        // Check if customer with same phone already exists
//        if (customerRepository.existsByPhone(CustomerDto.getPhone())) {
//            throw new IllegalArgumentException("Customer with phone " + CustomerDto.getPhone() + " already exists");
//        }

        // Check if email already exists (if provided)
//        if (CustomerDto.getEmail() != null && !CustomerDto.getEmail().isEmpty()
//                && customerRepository.existsByEmail(CustomerDto.getEmail())) {
//            throw new IllegalArgumentException("Customer with email " + CustomerDto.getEmail() + " already exists");
//        }

        Customer customer = modelMapper.map(CustomerDto, Customer.class);
        customer.setUpdatedAt(LocalDateTime.now());
        System.out.println("id>>>>"+customer.getUpdatedAt());
        Customer savedCustomer = customerRepository.save(customer);
        return modelMapper.map(savedCustomer, CustomerDto.class);
    }

    @Override
    @Transactional
    public CustomerDto updateCustomer(Long id, CustomerDto CustomerDto) {
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));

        // Check if phone is being changed and new phone already exists
        if (!existingCustomer.getPhone().equals(CustomerDto.getPhone())
                && customerRepository.existsByPhone(CustomerDto.getPhone())) {
            throw new IllegalArgumentException("Phone number " + CustomerDto.getPhone() + " already exists");
        }

        // Check if email is being changed and new email already exists
        if (CustomerDto.getEmail() != null && !CustomerDto.getEmail().isEmpty()
                && !CustomerDto.getEmail().equals(existingCustomer.getEmail())
                && customerRepository.existsByEmail(CustomerDto.getEmail())) {
            throw new IllegalArgumentException("Email " + CustomerDto.getEmail() + " already exists");
        }

        modelMapper.map(CustomerDto, existingCustomer);
        Customer updatedCustomer = customerRepository.save(existingCustomer);
        return modelMapper.map(updatedCustomer, CustomerDto.class);
    }

    @Override
    public CustomerDto getCustomerById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
        return modelMapper.map(customer, CustomerDto.class);
    }

    @Override
    public CustomerDto getCustomerByPhone(String phone) {
        Customer customer = customerRepository.findByPhone(phone)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with phone: " + phone));
        return modelMapper.map(customer, CustomerDto.class);
    }

    @Override
    public List<CustomerDto> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(customer -> modelMapper.map(customer, CustomerDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<CustomerDto> searchCustomers(String searchTerm) {
        return customerRepository.searchCustomers(searchTerm).stream()
                .map(customer -> modelMapper.map(customer, CustomerDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<Customer> findByPhoneContaining(String phone) {
        return customerRepository.findByPhoneContaining(phone);
    }

    @Override
    @Transactional
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }

    @Override
    public boolean existsByPhone(String phone) {
        return customerRepository.existsByPhone(phone);
    }

    @Override
    public boolean existsByEmail(String email) {
        return customerRepository.existsByEmail(email);
    }
}