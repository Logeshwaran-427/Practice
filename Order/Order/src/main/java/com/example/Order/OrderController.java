package com.example.Order;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class OrderController {

    final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/add")
    public String postMethodName(@RequestBody Orders orders) {
        //TODO: process POST request
        
        return orderService.addOrder(orders);
    }

    @GetMapping("/get")
    public List<Orders> getMethodName() {
        return orderService.getOrders();
    }
    
    
    
}
