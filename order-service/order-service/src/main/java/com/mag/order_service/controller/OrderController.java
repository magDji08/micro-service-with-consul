package com.mag.order_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private DiscoveryClient discoveryClient;

    @Autowired
    private RestTemplate restTemplate;


    // Exemple simple : passer une commande et vérifier un produit
    @GetMapping("/create/{productId}")
    public String createOrder(@PathVariable Long productId) {
        // Récupérer l'adresse du service product-service depuis Consul
        List<String> instances = discoveryClient.getInstances("product-service")
                .stream()
                .map(si -> si.getUri().toString())
                .toList();

        if (instances.isEmpty()) {
            return "Aucune instance du service product-service trouvée";
        }

        String productServiceUrl = instances.get(0); // On prend la première instance
        String productInfo = restTemplate.getForObject(productServiceUrl + "/products/" + productId, String.class);

        return "Commande créée avec succès pour le produit : " + productInfo;
    }
}
