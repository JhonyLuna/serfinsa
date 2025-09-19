package com.serfinsa.backend.repositories;

import com.serfinsa.backend.models.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Product findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT p FROM Product p WHERE p.productType.id = :productTypeId")
    List<Product> findByProductTypeId(@Param("productTypeId") Long productTypeId);
    
    @Query("SELECT p FROM Product p WHERE p.createdBy.email = :userEmail")
    List<Product> findByCreatedByEmail(@Param("userEmail") String userEmail);
}
