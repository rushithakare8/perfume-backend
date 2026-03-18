package com.datatable.practice.dao;

import com.datatable.practice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

Optional<Customer> findByPhone(String phone);
Optional<Customer> findByEmail(String email);
List<Customer> findByNameContainingIgnoreCase(String name);
List<Customer> findByPhoneContaining(String phone);

    // FIXED: Added space after OR
    @Query(value = "SELECT * FROM customers c WHERE " +
            "LOWER(c.name) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "c.phone LIKE CONCAT('%', :search, '%') OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT('%', :search, '%'))",
            nativeQuery = true)
    List<Customer> searchCustomers(@Param("search") String search);

boolean existsByPhone(String phone);
boolean existsByEmail(String email);
}
