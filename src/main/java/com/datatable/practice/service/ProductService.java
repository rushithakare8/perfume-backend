package com.datatable.practice.service;

import com.datatable.practice.dto.ProductRequestDto;
import com.datatable.practice.entities.Product;
import com.datatable.practice.entities.ProductVarient;

import java.util.List;

public interface ProductService {

    Product addProduct(ProductRequestDto dto);

    List<ProductVarient> getAllProducts();

    boolean reduceStock(String productcode, int quantity);

}
