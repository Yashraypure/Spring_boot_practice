package com.shopingcart.shop.services;
import com.shopingcart.shop.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductServices {

    private List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101, "Iphone", 50000),
            new Product(102, "Canon Camera", 70000),
            new Product(103, "Mic", 10000)
    ));

    public List<Product> getProductList() {
        return products;
    }

    public Product getProductbyID( int prodID ){
    return products.stream()
            .filter(p -> p.getProdID() == prodID)
            .findFirst()
            .orElse(new Product(000,"no Items",000));
    }

    public String addproduct(Product prod) {
       products.add(prod);
       return "product is added";
    }

    public String deleteprodbyID(int prodID){
        products.removeIf(p -> p.getProdID() == prodID);
        return "successfuly deleted";
    }
        public String updateprodbyID(int prodID,Product updatedprod){

        for(int i = 0; i < products.size() ; i++){
         Product p = products.get(i);
         if (p.getProdID() == prodID){
             products.set(i, updatedprod); // replace old with new
             return "Product updated successfully!";
         }
        }
        return "product not fount";
    }
}

