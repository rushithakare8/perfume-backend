package com.datatable.practice.serviceImpl;

import com.datatable.practice.dao.ProductRepository;
import com.datatable.practice.dao.ProductVarientRepository;
import com.datatable.practice.dto.ProductRequestDto;
import com.datatable.practice.dto.ProductVariantRequestDto;
import com.datatable.practice.entities.Product;
import com.datatable.practice.entities.ProductVarient;
import com.datatable.practice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductVarientRepository productVarientRepository;

    @Override
    public Product addProduct(ProductRequestDto dto) {
        Product product = new Product();
        product.setProductCode("PERF-" + UUID.randomUUID().toString().substring(0, 8));
        product.setProductName(dto.getProductName());
        product.setBrand(dto.getBrand());
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        productRepository.save(product); // ✅ save once

        for (ProductVariantRequestDto v : dto.getVarients()) {


            ProductVarient variant = new ProductVarient();
            variant.setProduct(product);
            variant.setSizeMl(v.getSizeMl());

            product.setPrice(v.getPrice());
            product.setQuantity(v.getQuantity());
            variant.setPrice(v.getPrice());
            variant.setQuantity(v.getQuantity());
            variant.setVarientCode(product.getProductCode() + "-" + v.getSizeMl() + "ML");

            productVarientRepository.save(variant);
        }

        return  new Product();
    }

    @Override
    public List<ProductVarient> getAllProducts() {
        ProductVarient productVarient = new ProductVarient();
        return productVarientRepository.findAll();

    }

    @Override
    public boolean reduceStock(String productcode, int quantity) {
        Product product = productRepository.findByProductCode(productcode).orElseThrow(()-> new RuntimeException(
                "Product not found"
        ));

        if(product.getQuantity() < quantity){
            throw new RuntimeException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - quantity);
        product.setUpdatedAt(LocalDateTime.now());

        productRepository.save(product);
        return true;
    }
}
