package com.springbootintuwaiqbootcamp.ecommerce.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {
    @NotEmpty(message = "MerchantStock ID must not be empty")
    private String id;

    @NotEmpty(message = "Product ID must not be empty")
    private String productID;

    @NotEmpty(message = "Merchant ID must not be empty")
    private String merchantID;

    @NotNull(message = "Stock must not be null")
    @Min(value = 11, message = "Stock must be at least more than 10")
    private Integer stock = 10; // at start = 10



}
