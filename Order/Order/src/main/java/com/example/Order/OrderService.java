package com.example.Order;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    final OrdeRepo ordeRepo;

    public OrderService(OrdeRepo ordeRepo) {
        this.ordeRepo = ordeRepo;
    }

    public String addOrder(Orders orders){
        ordeRepo.save(orders);
        
        return "Order saved successfully";
    }

    public List<Orders> getOrders(){
        return ordeRepo.findAll();
    }



    
}
