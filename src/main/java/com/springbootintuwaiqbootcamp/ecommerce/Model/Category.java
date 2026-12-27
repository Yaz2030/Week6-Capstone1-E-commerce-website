package com.springbootintuwaiqbootcamp.ecommerce.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {
    @NotEmpty(message = "Category ID must be not empty")
    private String id;

    @NotEmpty(message = "Category name cannot be empty")
    @Size(min = 4, message = "Category name's length must be more than 3 characters")
    private String name;
}
