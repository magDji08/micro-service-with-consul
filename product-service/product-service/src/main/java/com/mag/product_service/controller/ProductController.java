package com.mag.product_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping("/products")
    public String getProducts() {
        return "Liste des produits disponibles 👕🍞💻";
    }

    @GetMapping("/products/{id}")
    public String getProduct(@PathVariable Long id) {
        return "Produit #" + id + " (Pain au chocolat)";
    }

}
