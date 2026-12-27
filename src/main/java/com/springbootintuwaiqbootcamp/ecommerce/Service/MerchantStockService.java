package com.springbootintuwaiqbootcamp.ecommerce.Service;

import com.springbootintuwaiqbootcamp.ecommerce.Model.Merchant;
import com.springbootintuwaiqbootcamp.ecommerce.Model.MerchantStock;
import com.springbootintuwaiqbootcamp.ecommerce.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class MerchantStockService {
    private final ProductService productService;
    private final MerchantService merchantService;

    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();

    public ArrayList<MerchantStock> getAllMerchantStocks(){
        return merchantStocks;
    }

    public int addMerchantStock(MerchantStock merchantStock){
        for (Product product : productService.products){
            if (product.getId().equalsIgnoreCase(merchantStock.getProductID())){

                for (Merchant merchant : merchantService.merchants){
                    if (merchant.getId().equalsIgnoreCase(merchantStock.getMerchantID())){
                        merchantStocks.add(merchantStock);
                        return 1; // added successfully
                    }

                }
                return 2; // merchant by id selected not found
            }
        }
        return 3; // product by id selected not found
    }

    public int updateMerchantStock(String id, MerchantStock merchantStock){
        for (int i = 0; i < merchantStocks.size(); i++){
            if (merchantStocks.get(i).getId().equalsIgnoreCase(id)){

                for (Product product : productService.products){
                    if (product.getId().equalsIgnoreCase(merchantStock.getProductID())){

                        for (Merchant merchant : merchantService.merchants){
                            if (merchant.getId().equalsIgnoreCase(merchantStock.getMerchantID())){
                                merchantStock.setId(merchantStocks.get(i).getId());
                                merchantStocks.set(i, merchantStock);
                                return 1; // updated successfully
                            }

                        }
                        return 2; // merchant by id selected not found
                    }
                }
                return 3; // product by id selected not found

            }
        }
        return 4; // merchantStock by id not found
    }


    public boolean deleteMerchantStock(String id){
        for (MerchantStock merchantStock : merchantStocks){
            if (merchantStock.getId().equalsIgnoreCase(id)){
                merchantStocks.remove(merchantStock);
                return true;
            }
        }
        return false;
    }
}
