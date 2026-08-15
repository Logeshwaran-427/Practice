package com.example.Order;

import java.util.List;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    final OrdeRepo ordeRepo;
    final KafkaTemplate<String,String> kafkaTemplate;

    public OrderService(OrdeRepo ordeRepo,KafkaTemplate<String,String> kafkaTemplate) {
        this.ordeRepo = ordeRepo;
        this.kafkaTemplate=kafkaTemplate;
    }


    public String addOrder(Orders orders){
        ordeRepo.save(orders);
        kafkaTemplate.send("notificationTopic","Your order "+orders.getId()+" placed successfully");
        return "Order saved successfully";
    }

    public List<Orders> getOrders(){
        return ordeRepo.findAll();
    }



    
}
