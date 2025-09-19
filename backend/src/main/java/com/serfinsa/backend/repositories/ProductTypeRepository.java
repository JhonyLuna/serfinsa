package com.serfinsa.backend.repositories;

import com.serfinsa.backend.models.entities.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductTypeRepository extends JpaRepository<ProductType, Long> {
    
    Optional<ProductType> findByName(String name);
    
    boolean existsByName(String name);
}
