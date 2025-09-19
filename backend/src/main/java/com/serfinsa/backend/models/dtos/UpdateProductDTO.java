package com.serfinsa.backend.models.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProductDTO {
    
    @NotNull(message = "El id es obligatorio")
    private Long id;
    
    private String name;
    private String description;
    
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private BigDecimal price;
    
    @PositiveOrZero(message = "El stock no puede ser negativo")
    private Integer stock;
    
    private Long productTypeId;
}
