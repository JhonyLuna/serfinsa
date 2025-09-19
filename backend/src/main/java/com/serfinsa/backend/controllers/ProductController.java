package com.serfinsa.backend.controllers;

import com.serfinsa.backend.models.dtos.MessageDTO;
import com.serfinsa.backend.models.dtos.ProductDTO;
import com.serfinsa.backend.models.dtos.UpdateProductDTO;
import com.serfinsa.backend.services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Productos", description = "Endpoints para gestión de productos")
@CrossOrigin(origins = "*")
public class ProductController {
    
    @Autowired
    private ProductService productService;

    @PostMapping
    @Operation(summary = "Crear producto", description = "Crea un nuevo producto (requiere autenticación)")
    public ResponseEntity<?> createProduct(@RequestBody @Valid ProductDTO data, Authentication authentication) {
        try {
            String userEmail = authentication.getName();
            ProductDTO createdProduct = productService.saveProduct(data, userEmail);
            return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new MessageDTO("Error al crear producto: " + e.getMessage()));
        }
    }

    @PutMapping
    @Operation(summary = "Actualizar producto", description = "Actualiza un producto existente (requiere autenticación)")
    public ResponseEntity<?> updateProduct(@RequestBody @Valid UpdateProductDTO data, Authentication authentication) {
        try {
            String userEmail = authentication.getName();
            ProductDTO updatedProduct = productService.updateProduct(data, userEmail);
            return ResponseEntity.ok(updatedProduct);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new MessageDTO("Error al actualizar producto: " + e.getMessage()));
        }
    }

    @GetMapping
    @Operation(summary = "Listar productos", description = "Obtiene todos los productos o filtra por ID o nombre")
    public ResponseEntity<?> getProducts(@RequestParam(required = false) Long id,
                                        @RequestParam(required = false) String name,
                                        @RequestParam(required = false) Long productTypeId) {
        try {
            if (id != null) {
                return productService.getProductById(id)
                    .map(p -> ResponseEntity.ok(List.of(p)))
                    .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(List.of()));
            }

            if (name != null) {
                return productService.getProductByName(name)
                    .map(p -> ResponseEntity.ok(List.of(p)))
                    .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(List.of()));
            }

            if (productTypeId != null) {
                List<ProductDTO> products = productService.getProductsByType(productTypeId);
                return ResponseEntity.ok(products);
            }

            List<ProductDTO> products = productService.getAllProducts();
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new MessageDTO("Error al obtener productos: " + e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID", description = "Obtiene un producto específico por su ID")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        try {
            return productService.getProductById(id)
                .map(p -> ResponseEntity.ok(p))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new MessageDTO("Error al obtener producto: " + e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", description = "Elimina un producto (requiere autenticación)")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id, Authentication authentication) {
        try {
            String userEmail = authentication.getName();
            productService.deleteProduct(id, userEmail);
            return ResponseEntity.ok(new MessageDTO("Producto eliminado exitosamente"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(new MessageDTO("Error al eliminar producto: " + e.getMessage()));
        }
    }
}
