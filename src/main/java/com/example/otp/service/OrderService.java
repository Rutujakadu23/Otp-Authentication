package com.example.otp.service;

import com.example.otp.model.Order;
import com.example.otp.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public Order placeOrder(Order order) {
        order.setStatus("placed");
        return orderRepository.save(order);
    }
}

