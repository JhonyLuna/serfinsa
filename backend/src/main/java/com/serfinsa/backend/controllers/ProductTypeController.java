package com.serfinsa.backend.controllers;

import com.serfinsa.backend.models.dtos.MessageDTO;
import com.serfinsa.backend.models.dtos.ProductTypeDTO;
import com.serfinsa.backend.models.entities.ProductType;
import com.serfinsa.backend.repositories.ProductTypeRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/product-types")
@Tag(name = "Tipos de Producto", description = "Endpoints para gestión de tipos de producto")
@CrossOrigin(origins = "*")
public class ProductTypeController {

    @Autowired
    private ProductTypeRepository productTypeRepository;

    @GetMapping
    @Operation(summary = "Listar tipos de producto", description = "Obtiene todos los tipos de producto disponibles")
    public ResponseEntity<?> getAllProductTypes() {
        try {
            List<ProductType> productTypes = productTypeRepository.findAll();
            List<ProductTypeDTO> productTypeDTOs = productTypes.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
            return ResponseEntity.ok(productTypeDTOs);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new MessageDTO("Error al obtener tipos de producto: " + e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener tipo de producto por ID", description = "Obtiene un tipo de producto específico por su ID")
    public ResponseEntity<?> getProductTypeById(@PathVariable Long id) {
        try {
            ProductType productType = productTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de producto no encontrado"));
            return ResponseEntity.ok(convertToDTO(productType));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new MessageDTO("Error al obtener tipo de producto: " + e.getMessage()));
        }
    }

    private ProductTypeDTO convertToDTO(ProductType productType) {
        ProductTypeDTO dto = new ProductTypeDTO();
        dto.setId(productType.getId());
        dto.setName(productType.getName());
        dto.setDescription(productType.getDescription());
        dto.setCreatedAt(productType.getCreatedAt());
        dto.setUpdatedAt(productType.getUpdatedAt());
        return dto;
    }
}
