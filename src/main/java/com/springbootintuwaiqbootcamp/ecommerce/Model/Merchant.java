package com.springbootintuwaiqbootcamp.ecommerce.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Merchant {
    @NotEmpty(message = "Merchant ID must not be empty")
    private String id;

    @NotEmpty(message = "Merchant name cannot be empty")
    @Size(min = 4, message = "Merchant name's length must be more than 3 characters")
    private String name;

}
