package com.springbootintuwaiqbootcamp.ecommerce.Service;

import com.springbootintuwaiqbootcamp.ecommerce.Model.Merchant;
import com.springbootintuwaiqbootcamp.ecommerce.Model.MerchantStock;
import com.springbootintuwaiqbootcamp.ecommerce.Model.Product;
import com.springbootintuwaiqbootcamp.ecommerce.Model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    public void addUser(User user){
        users.add(user);
    }

    public boolean updateUser(String id, User user){
        for (int i = 0; i < users.size(); i++){
            if (users.get(i).getId().equalsIgnoreCase(id)){
                user.setId(users.get(i).getId());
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

}
