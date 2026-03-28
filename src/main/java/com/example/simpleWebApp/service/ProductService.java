package com.example.simpleWebApp.service;

import com.example.simpleWebApp.model.Product;
import com.example.simpleWebApp.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    /*List<Product> products = new ArrayList<>(Arrays.asList(new Product(101,"Iphone",4500),
            new Product(102,"Tablet",3000),
            new Product(103,"GoPro",4000)));*/

    public List<Product> getProducts() {
         /*return products;*/
        return productRepo.findAll();
    }

    public Product getProduct(int id) {
        /*return products.stream()
                .filter(product -> product.getPid() == id)
                .findFirst().get();*/
        return productRepo.findById(id).orElse(new Product());
    }

    public void addProduct(Product product) {
        /*products.add(product);*/
        productRepo.save(product);
    }

    public void updateProduct(Product product) {
        /*int index = 0;
        for(int i = 0; i < products.size(); i++) {
            if(products.get(i).getPid() == product.getPid()) {
                index = i;
                products.set(index, product);
            }
        }*/
        productRepo.save(product);
    }

    public void deleteProduct(int id) {
        /*int index = 0;
        for(int i = 0; i < products.size(); i++) {
            if(products.get(i).getPid() == id) {
                index = i;
                products.remove(index);
            }
        }*/
        productRepo.deleteById(id);
    }
}
