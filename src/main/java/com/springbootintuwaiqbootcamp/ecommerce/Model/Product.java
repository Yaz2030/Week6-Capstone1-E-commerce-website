package com.springbootintuwaiqbootcamp.ecommerce.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    @NotEmpty(message = "Product ID must not be empty")
    private String id;

    @NotEmpty(message = "Product name cannot be empty")
    @Size(min = 4, message = "Product name's length must be more than 3 characters")
    private String name;

    @NotNull(message = "Price must not be empty")
    @Positive(message = "Price must be a positive number")
    private Double price;

    @NotEmpty(message = "Category ID must not be empty")
    private String categoryID;



}
