package com.datatable.practice.dao;

import com.datatable.practice.dto.ProductRequestDto;
import com.datatable.practice.entities.ProductVarient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductVarientRepository extends JpaRepository<ProductVarient, Long> {
    Optional<ProductVarient> findByVarientCode(String variantCode);

    List<ProductVarient> findByProductId(Long productId);

    boolean existsByProductIdAndSizeMl(Long productId, Integer sizeMl);
}
