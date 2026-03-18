package com.datatable.practice.dao;

import com.datatable.practice.entities.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Long>{

    Optional<Shop> findByName(String shopName);
    Optional<Shop> findByShopCode(String shopCode);
    List<Shop> findByIsActiveTrue();
    Boolean existsByName(String shopName);
}
