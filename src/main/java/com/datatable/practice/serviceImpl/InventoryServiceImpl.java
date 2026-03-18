package com.datatable.practice.serviceImpl;

import com.datatable.practice.dao.ProductRepository;
import com.datatable.practice.dao.ProductVarientRepository;
import com.datatable.practice.dto.InventoryResponseDto;
import com.datatable.practice.dto.VarientStockDto;
import com.datatable.practice.entities.Product;
import com.datatable.practice.entities.ProductVarient;
import com.datatable.practice.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductVarientRepository productVarientRepository;

    public static final int LOW_STOCK_THRESHOLD = 10;

    public InventoryServiceImpl(ProductRepository prodRepo, ProductVarientRepository prodvarRepo){
        this.productRepository = prodRepo;
        this.productVarientRepository = prodvarRepo;
    }
    @Override
    public List<InventoryResponseDto> getInventory() {

        List<Product> products = productRepository.findAll();
        List<InventoryResponseDto> response = new ArrayList<>();

        for(Product pd: products){
            InventoryResponseDto  dto = new InventoryResponseDto();
            dto.setProductCode(pd.getProductCode());
            dto.setProductName(pd.getProductName());
            dto.setBrand(pd.getBrand());


            List<ProductVarient> varients = productVarientRepository.findByProductId(pd.getId());
            List<VarientStockDto> varientDto = new ArrayList<>();

            for(ProductVarient varient: varients){
                VarientStockDto vs = new VarientStockDto();
                vs.setVariantCode(varient.getVarientCode());
                vs.setSizeMl(varient.getSizeMl());
                vs.setPrice(varient.getPrice());
                vs.setQuantity(varient.getQuantity());
                vs.setLowStock(varient.getQuantity() <= LOW_STOCK_THRESHOLD);

                varientDto.add(vs);
            }

            dto.setVariants(varientDto);
            response.add(dto);

        }
        return response;
    }
}
