package com.datatable.practice.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;


@Entity
@Table(name="order_items")
@Data
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "product_varient_id")
    private ProductVarient productVarient;

    @Column(nullable = false)
    private String productName;

    @Column(name = "size_ml", nullable = false)
    private Integer sizeMl;

    private Integer quantity;

    private Double price;

    private Double totalPrice;

    private LocalDateTime createdAt;

    @PrePersist
    protected  void onCreate(){
        createdAt = LocalDateTime.now();
    }

}
