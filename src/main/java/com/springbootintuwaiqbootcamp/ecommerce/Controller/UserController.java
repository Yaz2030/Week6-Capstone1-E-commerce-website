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
        if (userService.addUser(user)){
            return ResponseEntity.status(201).body(new ApiResponse("User added successfully"));
        }


        return ResponseEntity.status(400).body(new ApiResponse("User is not veteran so loyalty points must be 0"));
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
            case -1:
                return ResponseEntity.status(400).body(new ApiResponse("User account is frozen"));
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


    @PutMapping("/buy-loyalty/{userID}/{productID}/{merchantID}")
    public ResponseEntity<?> buyWithLoyalty(@PathVariable String userID,
                                            @PathVariable String productID,
                                            @PathVariable String merchantID) {
        int result = userService.buyWithLoyalty(userID, productID, merchantID);
        switch (result) {
            case -1:
                return ResponseEntity.status(400).body(new ApiResponse("User account is frozen"));
            case 0:
                return ResponseEntity.status(404).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(404).body(new ApiResponse("Product not found"));
            case 3:
                return ResponseEntity.status(404).body(new ApiResponse("Merchant not found"));
            case 4:
                return ResponseEntity.status(404).body(new ApiResponse("Merchant stock not found"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("Product out of stock"));
            case 6:
                return ResponseEntity.status(400).body(new ApiResponse("The user has not enough money"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Purchased successfully"));
    }



    @PutMapping("/redeem-buy/{userID}/{productID}/{merchantID}/{points}")
    public ResponseEntity<?> redeemBuy(@PathVariable String userID,
                                       @PathVariable String productID,
                                       @PathVariable String merchantID,
                                       @PathVariable int points) {
        int result = userService.redeemBuy(userID, productID, merchantID, points);
        switch (result) {
            case -1:
                return ResponseEntity.status(400).body(new ApiResponse("User account is frozen"));
            case 0:
                return ResponseEntity.status(404).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(404).body(new ApiResponse("Product not found"));
            case 3:
                return ResponseEntity.status(404).body(new ApiResponse("Merchant not found"));
            case 4:
                return ResponseEntity.status(404).body(new ApiResponse("Merchant stock not found"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("Product out of stock"));
            case 6:
                return ResponseEntity.status(400).body(new ApiResponse("The user has not enough money"));
            case 7:
                return ResponseEntity.status(400).body(new ApiResponse("Points must be greater than 0"));
            case 8:
                return ResponseEntity.status(400).body(new ApiResponse("Not enough loyalty points"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Purchased using loyalty points"));
    }


    @PutMapping("/convert-points/{userID}/{points}")
    public ResponseEntity<?> convertPoints(@PathVariable String userID,
                                           @PathVariable int points) {
        int result = userService.convertPointsToBalance(userID, points);
        switch (result) {
            case -1:
                return ResponseEntity.status(400).body(new ApiResponse("User account is frozen"));
            case 0:
                return ResponseEntity.status(404).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Points must be greater than 0"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Not enough loyalty points"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Points converted to balance successfully"));
    }


    @PutMapping("/transfer-points/{fromUserID}/{toUserID}/{points}")
    public ResponseEntity<?> transferPoints(@PathVariable String fromUserID,
                                            @PathVariable String toUserID,
                                            @PathVariable int points) {
        int result = userService.transferPoints(fromUserID, toUserID, points);
        switch (result) {
            case -1:
                return ResponseEntity.status(400).body(new ApiResponse("Sender account is frozen"));
            case -3:
                return ResponseEntity.status(400).body(new ApiResponse("Receiver account is frozen"));
            case 0:
                return ResponseEntity.status(404).body(new ApiResponse("Sender not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("Points must be greater than 0"));
            case 3:
                return ResponseEntity.status(400).body(new ApiResponse("Cannot transfer points to the same user"));
            case 4:
                return ResponseEntity.status(404).body(new ApiResponse("Receiver not found"));
            case 5:
                return ResponseEntity.status(400).body(new ApiResponse("Not enough loyalty points"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Points transferred successfully"));
    }

    @PutMapping("/freeze/{adminID}/{userID}")
    public ResponseEntity<?> freezeUser(@PathVariable String adminID,
                                        @PathVariable String userID) {
        int result = userService.freezeUser(adminID, userID);
        switch (result) {
            case -2:
                return ResponseEntity.status(400).body(new ApiResponse("Admin not found or Only Admin can freeze accounts"));
            case 0:
                return ResponseEntity.status(404).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("User account is already frozen"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("User account frozen successfully"));
    }

    @PutMapping("/unfreeze/{adminID}/{userID}")
    public ResponseEntity<?> unfreezeUser(@PathVariable String adminID,
                                          @PathVariable String userID) {
        int result = userService.unfreezeUser(adminID, userID);
        switch (result) {
            case -2:
                return ResponseEntity.status(400).body(new ApiResponse("Only Admin can unfreeze accounts"));
            case 0:
                return ResponseEntity.status(404).body(new ApiResponse("User not found"));
            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("User account is not frozen"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("User account unfrozen successfully"));
    }
}
