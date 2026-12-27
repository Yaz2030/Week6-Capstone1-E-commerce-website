package com.springbootintuwaiqbootcamp.ecommerce.Service;

import com.springbootintuwaiqbootcamp.ecommerce.Model.Category;
import com.springbootintuwaiqbootcamp.ecommerce.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final CategoryService categoryService;
    ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getAllProducts(){
        return products;
    }


    //in this method I checked for category id if it existed will return true
    // if not found a category will return false
    public boolean addProduct(Product product){
        for (Category category : categoryService.categories){
            if (category.getId().equalsIgnoreCase(product.getCategoryID())){
                products.add(product);
                return true;
            }
        }
        return false;

    }

    public int updateProduct(String id, Product product){
        for (int i = 0; i < products.size(); i++){
            if (products.get(i).getId().equalsIgnoreCase(id)){

                for (Category category : categoryService.categories){
                    if (category.getId().equalsIgnoreCase(product.getCategoryID())){
                        product.setId(products.get(i).getId());
                        products.set(i, product);
                        return 1; //if done every thing
                    }
                }
                return 2; // if category not exist
            }
        }
        // product not found
        return 3;
    }

    public boolean deleteProduct(String id){
        for (Product product : products){
            if (product.getId().equalsIgnoreCase(id)){
                products.remove(product);
                return true;
            }
        }
        return false;
    }



}

