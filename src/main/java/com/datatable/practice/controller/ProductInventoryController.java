package com.datatable.practice.controller;

import com.datatable.practice.dto.ProductRequestDto;
import com.datatable.practice.entities.Product;
import com.datatable.practice.entities.ProductVarient;
import com.datatable.practice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/cashier/inventory")
public class ProductInventoryController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add")
    public Product addProduct(@RequestBody ProductRequestDto dto){
        return productService.addProduct(dto);
    }

    @GetMapping("/all")
    public List<ProductVarient> getAllProducts(){
        return productService.getAllProducts();
    }
}
