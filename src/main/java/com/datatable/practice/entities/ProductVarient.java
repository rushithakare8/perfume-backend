package com.datatable.practice.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name="product_varient")
@Data
public class ProductVarient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String varientCode;

    private Integer sizeMl;

    private BigDecimal price;

    private Integer quantity;


    @ManyToOne
    @JoinColumn(name="product_id")
    private Product product;
}
