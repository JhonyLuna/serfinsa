package com.serfinsa.backend.services;

import com.serfinsa.backend.models.dtos.ProductDTO;
import com.serfinsa.backend.models.dtos.UpdateProductDTO;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    ProductDTO saveProduct(ProductDTO data, String userEmail);
    ProductDTO updateProduct(UpdateProductDTO data, String userEmail);
    Optional<ProductDTO> getProductById(Long id);
    Optional<ProductDTO> getProductByName(String name);
    List<ProductDTO> getAllProducts();
    void deleteProduct(Long id, String userEmail);
    List<ProductDTO> getProductsByType(Long productTypeId);
}
