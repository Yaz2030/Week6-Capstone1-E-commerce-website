package com.springbootintuwaiqbootcamp.ecommerce.Service;

import com.springbootintuwaiqbootcamp.ecommerce.Model.Merchant;
import com.springbootintuwaiqbootcamp.ecommerce.Model.MerchantStock;
import com.springbootintuwaiqbootcamp.ecommerce.Model.Product;
import com.springbootintuwaiqbootcamp.ecommerce.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class UserService {
    private final MerchantStockService merchantStockService;
    private final ProductService productService;
    private final MerchantService merchantService;
    private final CategoryService categoryService;

    ArrayList<User> users = new ArrayList<>();


    public ArrayList<User> getAllUsers() {
        return users;
    }

    public boolean addUser(User user){
        if (!isVeteran(user) && user.getLoyaltyPoints() > 0){
            return false;
        }
        user.setFrozen(false);
        users.add(user);
        return true;
    }

    public boolean updateUser(String id, User user){
        for (int i = 0; i < users.size(); i++){
            if (users.get(i).getId().equalsIgnoreCase(id)){
                user.setId(users.get(i).getId());
                user.setFrozen(users.get(i).isFrozen());
                users.set(i, user);
                return true;
            }
        }
        return false;
    }

    public boolean deleteUser(String id){
        for (User user : users){
            if (user.getId().equalsIgnoreCase(id)){
                users.remove(user);
                return true;
            }
        }
        return false;
    }


    public int buyProduct(String userID, String productID, String merchantID){
        for (User user : users) {
            if (user.getId().equalsIgnoreCase(userID)) {
                if (user.isFrozen()) {
                    return -1; // account is frozen
                }
                for (Product product : productService.products) {
                    if (product.getId().equalsIgnoreCase(productID)) {

                        for (Merchant merchant : merchantService.merchants) {
                            if (merchant.getId().equalsIgnoreCase(merchantID)) {

                                for (MerchantStock merchantStock : merchantStockService.merchantStocks) {
                                    if (merchantStock.getProductID().equalsIgnoreCase(productID) && merchantStock.getMerchantID().equalsIgnoreCase(merchantID)) {
                                        if (merchantStock.getStock() < 1) {
                                            return 1;// There are no products in stock
                                        }
                                        if (user.getBalance() < product.getPrice()){
                                            return 2;// The user not has enough money
                                        }

                                        user.setBalance(user.getBalance() - product.getPrice());
                                        merchantStock.setStock(merchantStock.getStock() - 1);
                                        return 3;// done

                                    }
                                }
                                return 4; // stock not found
                            }
                        }
                        return 5; //merchant not found
                    }
                }
                return 6; //product not found
            }
        }
        return 7; // user with selected id not found
    }


    public boolean isVeteran(User user){
        LocalDate oneYearAgo = LocalDate.now().minusYears(1);
        if (!user.getRegisteredAt().isAfter(oneYearAgo)){
            return true;
        }
        return false;
    }


    public int buyWithLoyalty(String userID, String productID, String merchantID) {
        for (User user : users) {
            if (user.getId().equalsIgnoreCase(userID)) {

                if (user.isFrozen()) {
                    return -1; // account is frozen
                }

                for (Product product : productService.products) {
                    if (product.getId().equalsIgnoreCase(productID)) {

                        for (Merchant merchant : merchantService.merchants) {
                            if (merchant.getId().equalsIgnoreCase(merchantID)) {

                                for (MerchantStock ms : merchantStockService.merchantStocks) {
                                    if (ms.getProductID().equalsIgnoreCase(productID)
                                            && ms.getMerchantID().equalsIgnoreCase(merchantID)) {

                                        if (ms.getStock() <= 0) {
                                            return 5; // out of stock
                                        }

                                        double finalPrice = product.getPrice();
                                        if (isVeteran(user)) {
                                            finalPrice = finalPrice * 0.90; //discount
                                        }

                                        if (user.getBalance() < finalPrice) {
                                            return 6; // user has not enough money
                                        }

                                        user.setBalance(user.getBalance() - finalPrice);
                                        ms.setStock(ms.getStock() - 1);

                                        int earnedPoints = (int) (finalPrice / 20);// 1 point for each 50$
                                        user.setLoyaltyPoints(user.getLoyaltyPoints() + earnedPoints);
                                        return 1; // success
                                    }
                                }
                                return 4; // stock not found
                            }
                        }
                        return 3; // merchant not found
                    }
                }
                return 2; // product not found
            }
        }
        return 0; // user not found
    }



    public int redeemBuy(String userID, String productID, String merchantID, int pointsToUse) {
        if (pointsToUse <= 0) {
            return 7;
        }
        for (User user : users) {
            if (user.getId().equalsIgnoreCase(userID)) {
                if (user.isFrozen()) {
                    return -1; // account is frozen
                }

                if (user.getLoyaltyPoints() < pointsToUse) {
                    return 8;
                }
                for (Product product : productService.products) {
                    if (product.getId().equalsIgnoreCase(productID)) {
                        for (Merchant merchant : merchantService.merchants) {
                            if (merchant.getId().equalsIgnoreCase(merchantID)) {
                                for (MerchantStock ms : merchantStockService.merchantStocks) {
                                    if (ms.getProductID().equalsIgnoreCase(productID)
                                            && ms.getMerchantID().equalsIgnoreCase(merchantID)) {
                                        if (ms.getStock() <= 0) {
                                            return 5;
                                        }
                                        double price = product.getPrice();
                                        int usedPoints = Math.min(pointsToUse, (int) price);
                                        double remainingAmount = price - usedPoints;
                                        if (user.getBalance() < remainingAmount) {
                                            return 6;
                                        }
                                        user.setLoyaltyPoints(user.getLoyaltyPoints() - usedPoints);
                                        user.setBalance(user.getBalance() - remainingAmount);
                                        ms.setStock(ms.getStock() - 1);
                                        return 1;
                                    }
                                }
                                return 4;
                            }
                        }
                        return 3;
                    }
                }
                return 2;
            }
        }
        return 0;
    }

    public int convertPointsToBalance(String userID, int points) {
        if (points <= 0) {
            return 2; // invalid points
        }
        for (User user : users) {
            if (user.getId().equalsIgnoreCase(userID)) {
                if (user.isFrozen()) {
                    return -1; // account is frozen
                }

                if (user.getLoyaltyPoints() < points) {
                    return 3; // not enough points
                }

                user.setLoyaltyPoints(user.getLoyaltyPoints() - points);
                user.setBalance(user.getBalance() + points); // 1point = 1$
                return 1; // success
            }
        }
        return 0; // user not found
    }

    public int transferPoints(String fromUserID, String toUserID, int points) {
        if (points <= 0) {
            return 2; // invalid points
        }
        if (fromUserID.equalsIgnoreCase(toUserID)) {
            return 3; // same user
        }

        User sender = null;
        for (User user : users) {
            if (user.getId().equalsIgnoreCase(fromUserID)) {
                sender = user;
                break;
            }
        }
        if (sender == null) {
            return 0; // sender not found
        }
        if (sender.isFrozen()) {
            return -1; // sender account is frozen
        }

        User receiver = null;
        for (User user : users) {
            if (user.getId().equalsIgnoreCase(toUserID)) {
                receiver = user;
                break;
            }
        }
        if (receiver == null) {
            return 4; // receiver not found
        }
        if (receiver.isFrozen()) {
            return -3; // receiver account is frozen
        }

        if (sender.getLoyaltyPoints() < points) {
            return 5; // not enough points
        }

        sender.setLoyaltyPoints(sender.getLoyaltyPoints() - points);
        receiver.setLoyaltyPoints(receiver.getLoyaltyPoints() + points);
        return 1; // success
    }



    public int freezeUser(String adminID, String userID) {
        User admin = null;
        for (User u : users) {
            if (u.getId().equalsIgnoreCase(adminID)) {
                admin = u;
                break;
            }
        }
        if (admin == null || !admin.getRole().equalsIgnoreCase("Admin")) {
            return -2; // not admin not found
        }

        for (User user : users) {
            if (user.getId().equalsIgnoreCase(userID)) {
                if (user.isFrozen()) {
                    return 2; // already frozen
                }
                user.setFrozen(true);
                return 1; // frozen
            }
        }
        return 0; // user not found
    }

    public int unfreezeUser(String adminID, String userID) {
        User admin = null;
        for (User u : users) {
            if (u.getId().equalsIgnoreCase(adminID)) {
                admin = u;
                break;
            }
        }
        if (admin == null || !admin.getRole().equalsIgnoreCase("Admin")) {
            return -2; // not admin
        }

        for (User user : users) {
            if (user.getId().equalsIgnoreCase(userID)) {
                if (!user.isFrozen()) {
                    return 2; // already not frozen
                }
                user.setFrozen(false);
                return 1; // unfrozen
            }
        }
        return 0; // user not found
    }


}
