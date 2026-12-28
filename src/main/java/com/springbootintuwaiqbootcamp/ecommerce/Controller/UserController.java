package com.springbootintuwaiqbootcamp.ecommerce.Controller;

import com.springbootintuwaiqbootcamp.ecommerce.Api.ApiResponse;
import com.springbootintuwaiqbootcamp.ecommerce.Model.User;
import com.springbootintuwaiqbootcamp.ecommerce.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/e-commerce/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers(){
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        userService.addUser(user);
        return ResponseEntity.status(201).body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id,
                                        @RequestBody @Valid User user,
                                        Errors errors){
        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if (userService.updateUser(id, user)){
            return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("User with selected id not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id){
        if (userService.deleteUser(id)){
            return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("User with selected id not found"));

    }


    @PutMapping("/buy/{userID}/{productID}/{merchantID}")
    public ResponseEntity<?> buyProduct(@PathVariable String userID,
                                        @PathVariable String productID,
                                        @PathVariable String merchantID){

        int result = userService.buyProduct(userID, productID, merchantID);

        switch (result){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("There are no products in stock"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("The user has not enough money"));
            case 4:
                return ResponseEntity.status(404).body(new ApiResponse("Merchant stock with selected product and merchant not found"));
            case 5:
                return ResponseEntity.status(404).body(new ApiResponse("Merchant with selected id not found"));
            case 6:
                return ResponseEntity.status(404).body(new ApiResponse("Product with selected id not found"));
            case 7:
                return ResponseEntity.status(404).body(new ApiResponse("User with selected id not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("User bought successfully"));
    }
}
