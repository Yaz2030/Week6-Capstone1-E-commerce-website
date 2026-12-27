package com.springbootintuwaiqbootcamp.ecommerce.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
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
    @PositiveOrZero(message = "Stock must be positive or zero")
    private Integer stock = 10; // at start = 10



}
