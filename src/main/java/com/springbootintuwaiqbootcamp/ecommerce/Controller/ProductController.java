package com.springbootintuwaiqbootcamp.ecommerce.Controller;

import com.springbootintuwaiqbootcamp.ecommerce.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.ecommerce.Model.Product;
import com.springbootintuwaiqbootcamp.ecommerce.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/e-commerce/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllProducts() {
        return ResponseEntity.status(200).body(productService.getAllProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        if (productService.addProduct(product)) {
            return ResponseEntity.status(200).body(new ApiResponse("Product Added Successfully"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("There is not category with entered id"));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id,
                                           @RequestBody @Valid Product product,
                                           Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int responseFromService = productService.updateProduct(id, product);

        switch (responseFromService) {
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("Product updated successfully"));
            case 2:
                //Category not found
                return ResponseEntity.status(404).body(new ApiResponse("Category with entered id not found"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Product with selected id not found"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id){
        if (productService.deleteProduct(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Product deleted successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Product with selected id not found"));
    }

}
