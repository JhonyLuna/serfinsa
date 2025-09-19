package com.serfinsa.backend.services.impl;

import com.serfinsa.backend.models.dtos.ProductDTO;
import com.serfinsa.backend.models.dtos.UpdateProductDTO;
import com.serfinsa.backend.models.entities.Product;
import com.serfinsa.backend.models.entities.ProductType;
import com.serfinsa.backend.models.entities.User;
import com.serfinsa.backend.repositories.ProductRepository;
import com.serfinsa.backend.repositories.ProductTypeRepository;
import com.serfinsa.backend.repositories.UserRepository;
import com.serfinsa.backend.services.ProductService;
import com.serfinsa.backend.utils.CustomException;
import com.serfinsa.backend.utils.ErrorType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private ProductTypeRepository productTypeRepository;
    
    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductDTO saveProduct(ProductDTO data, String userEmail) {
        try {
            // Verificar si el producto ya existe
            Product existingProduct = productRepository.findByNameContainingIgnoreCase(data.getName());
            if (existingProduct != null) {
                throw new CustomException(ErrorType.DUPLICATE_ENTITY, data.getName());
            }

            // Obtener el usuario
            User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new CustomException("Usuario no encontrado", ErrorType.USER_NOT_FOUND));

            // Obtener el tipo de producto si se especifica
            ProductType productType = null;
            if (data.getProductTypeId() != null) {
                productType = productTypeRepository.findById(data.getProductTypeId())
                    .orElseThrow(() -> new CustomException("Tipo de producto no encontrado", ErrorType.BAD_REQUEST));
            }

            // Crear el producto
            Product product = new Product();
            product.setName(data.getName());
            product.setDescription(data.getDescription());
            product.setPrice(data.getPrice());
            product.setStock(data.getStock());
            product.setProductType(productType);
            product.setCreatedBy(user);

            Product savedProduct = productRepository.save(product);
            return convertToDTO(savedProduct);

        } catch (CustomException e) {
            throw e;
        } catch (Exception e) {
            throw new CustomException(ErrorType.INTERNAL_ERROR, "Error al guardar el producto: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductDTO updateProduct(UpdateProductDTO data, String userEmail) {
        try {
            Product product = productRepository.findById(data.getId())
                .orElseThrow(() -> new CustomException("Producto no encontrado", ErrorType.BAD_REQUEST));

            // Verificar que el usuario sea el creador del producto o admin
            User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new CustomException("Usuario no encontrado", ErrorType.USER_NOT_FOUND));

            if (!product.getCreatedBy().getId().equals(user.getId()) && 
                !user.getAuthorities().stream().anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"))) {
                throw new CustomException("No tienes permisos para actualizar este producto", ErrorType.BAD_REQUEST);
            }

            if (data.getName() != null) {
                product.setName(data.getName());
            }
            if (data.getDescription() != null) {
                product.setDescription(data.getDescription());
            }
            if (data.getPrice() != null) {
                product.setPrice(data.getPrice());
            }
            if (data.getStock() != null) {
                product.setStock(data.getStock());
            }
            if (data.getProductTypeId() != null) {
                ProductType productType = productTypeRepository.findById(data.getProductTypeId())
                    .orElseThrow(() -> new CustomException("Tipo de producto no encontrado", ErrorType.BAD_REQUEST));
                product.setProductType(productType);
            }

            Product updatedProduct = productRepository.save(product);
            return convertToDTO(updatedProduct);

        } catch (CustomException e) {
            throw e;
        } catch (Exception e) {
            throw new CustomException(ErrorType.INTERNAL_ERROR, "Error al actualizar el producto: " + e.getMessage());
        }
    }

    @Override
    public Optional<ProductDTO> getProductById(Long id) {
        try {
            return productRepository.findById(id)
                .map(this::convertToDTO);
        } catch (Exception e) {
            throw new CustomException(ErrorType.INTERNAL_ERROR, "Error al obtener el producto: " + e.getMessage());
        }
    }

    @Override
    public Optional<ProductDTO> getProductByName(String name) {
        try {
            Product product = productRepository.findByNameContainingIgnoreCase(name);
            return product != null ? Optional.of(convertToDTO(product)) : Optional.empty();
        } catch (Exception e) {
            throw new CustomException(ErrorType.INTERNAL_ERROR, "Error al buscar el producto: " + e.getMessage());
        }
    }

    @Override
    public List<ProductDTO> getAllProducts() {
        try {
            return productRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        } catch (Exception e) {
            throw new CustomException(ErrorType.INTERNAL_ERROR, "Error al obtener productos: " + e.getMessage());
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduct(Long id, String userEmail) {
        try {
            Product product = productRepository.findById(id)
                .orElseThrow(() -> new CustomException("Producto no encontrado", ErrorType.BAD_REQUEST));

            // Verificar que el usuario sea el creador del producto o admin
            User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new CustomException("Usuario no encontrado", ErrorType.USER_NOT_FOUND));

            if (!product.getCreatedBy().getId().equals(user.getId()) && 
                !user.getAuthorities().stream().anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"))) {
                throw new CustomException("No tienes permisos para eliminar este producto", ErrorType.BAD_REQUEST);
            }

            productRepository.delete(product);

        } catch (CustomException e) {
            throw e;
        } catch (Exception e) {
            throw new CustomException(ErrorType.INTERNAL_ERROR, "Error al eliminar el producto: " + e.getMessage());
        }
    }

    @Override
    public List<ProductDTO> getProductsByType(Long productTypeId) {
        try {
            return productRepository.findByProductTypeId(productTypeId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        } catch (Exception e) {
            throw new CustomException(ErrorType.INTERNAL_ERROR, "Error al obtener productos por tipo: " + e.getMessage());
        }
    }

    private ProductDTO convertToDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setStock(product.getStock());
        dto.setCreatedAt(product.getCreatedAt());
        dto.setUpdatedAt(product.getUpdatedAt());

        if (product.getProductType() != null) {
            dto.setProductTypeId(product.getProductType().getId());
            dto.setProductTypeName(product.getProductType().getName());
        }

        if (product.getCreatedBy() != null) {
            dto.setCreatedById(product.getCreatedBy().getId());
            dto.setCreatedByFullName(product.getCreatedBy().getFullName());
        }

        return dto;
    }
}