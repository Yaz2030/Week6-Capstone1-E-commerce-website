package com.springbootintuwaiqbootcamp.ecommerce.Controller;

import com.springbootintuwaiqbootcamp.ecommerce.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.ecommerce.Model.MerchantStock;
import com.springbootintuwaiqbootcamp.ecommerce.Service.MerchantService;
import com.springbootintuwaiqbootcamp.ecommerce.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/e-commerce/merchant-stock/")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getAllMerchantStocks());
    }

    @PostMapping("add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock merchantStock,
                                              Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int result = merchantStockService.addMerchantStock(merchantStock);

        switch (result){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("Merchant stock added successfully"));
            case 2:
                return ResponseEntity.status(404).body(new ApiResponse("Merchant by id selected not found"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("product by id selected not found"));
    }
}
