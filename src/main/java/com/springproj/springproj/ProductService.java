package com.springproj.springproj;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component
public class ProductService {

    @Autowired
    ProductDB db;

    @PostMapping("/products")
    public void addProduct(@RequestBody Product product) {
        db.save(product);
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return db.findAll();
    }

    @GetMapping("/product/{name}")
    public Product getProduct(@PathVariable String name) {
        return db.findByName(name);
    }

    // public List<Product> getAllPlaceProducts(String place) {
    // List<Product> placeProducts = new ArrayList<>();
    // for (Product product : products) {
    // if (product.getPlace().equals(place)) {
    // placeProducts.add(product);
    // }
    // }
    // return placeProducts;
    // }

    // public List<Product> getAllNotWarrantyProducts(int currentYear) {
    // List<Product> placeProducts = new ArrayList<>();
    // for (Product product : products) {
    // if (product.getWarranty() < currentYear) {
    // placeProducts.add(product);
    // }
    // }
    // return placeProducts;
    // }

    // public List<Product> getAllProductsContainsText(String text) {
    // List<Product> placeProducts = new ArrayList<>();
    // String lowerText = text.toLowerCase();
    // for (Product product : products) {
    // if (product.getName().toLowerCase().contains(lowerText)
    // || product.getPlace().toLowerCase().contains(lowerText)
    // || product.getType().toLowerCase().contains(lowerText)) {
    // placeProducts.add(product);
    // }
    // }
    // return placeProducts;
    // }
}
