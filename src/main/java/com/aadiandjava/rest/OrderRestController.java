package com.aadiandjava.rest;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class OrderRestController {

    @Autowired
    RestTemplate restTemplate;

    @GetMapping("/order/{orderId}")
    public ResponseEntity<Map<String, Object>> getOrderById(@PathVariable Integer orderId) {

        Map<String, Object> order = new LinkedHashMap<>();

        Map customer = restTemplate.getForObject(
                "http://localhost:8080/customer/101",
                Map.class);

        order.put("orderId", orderId);
        order.put("name", "Laptop");
        order.put("price", 4500.67);
        order.put("qty", 5);
        order.put("deliveryAddress",
                "Flat No. 4043, Shivam Apartment, Hadapsar, Pune 411028");

        order.put("customer", customer);

        return new ResponseEntity<>(order, HttpStatus.OK);
    }
}