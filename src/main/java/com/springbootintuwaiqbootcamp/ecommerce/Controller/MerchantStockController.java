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



    @PutMapping("update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id,
                                              @RequestBody @Valid MerchantStock merchantStock,
                                              Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        int result = merchantStockService.updateMerchantStock(id, merchantStock);

        switch (result){
            case 1:
                return ResponseEntity.status(200).body(new ApiResponse("Merchant stock updated successfully"));
            case 2:
                return ResponseEntity.status(404).body(new ApiResponse("Merchant by id selected not found"));
            case 3:
                return ResponseEntity.status(404).body(new ApiResponse("product by id selected not found"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Merchant stock by id selected not found"));

    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id){
        if (merchantStockService.deleteMerchantStock(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant stock deleted successfully"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("The Merchant stock with id selected not found "));
    }


    @PutMapping("/add-stock/{merchantStockID}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable String merchantStockID, @PathVariable int amount){
      String result = merchantStockService.addStock(merchantStockID, amount);

       switch (result){
           case "Non Merchant":
            return ResponseEntity.status(404).body(new ApiResponse("Merchant with selected id not found"));
            case "Non Product":
            return ResponseEntity.status(404).body(new ApiResponse("Product with selected id not found"));
            case "Non Merchant stock":
            return ResponseEntity.status(404).body(new ApiResponse("Merchant Stock with selected id not found"));
           case "amount must be positive":
               return ResponseEntity.status(400).body(new ApiResponse("Amount must be positive to increase the stock"));
       }
       return ResponseEntity.status(200).body(new ApiResponse("Stock number added successfully by " + amount));
    }
}
