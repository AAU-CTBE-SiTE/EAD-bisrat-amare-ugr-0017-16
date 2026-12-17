
package com.craft.orderservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.craft.orderservice.model.Orders;
import com.craft.orderservice.repository.OrderRepo;

@Service
public class OrderService {

    private final OrderRepo orderRepo;

    public OrderService(OrderRepo orderRepo) {
        this.orderRepo = orderRepo;
    }

    public List<Orders> getAllOrders() {
        return orderRepo.findAll();
    }

    public List<Orders> getOrdersByCustomerId(String customerId) {
        return orderRepo.findByCustomerId(customerId);
    }

    public Optional<Orders> getOrderById(String id) {
        return orderRepo.findById(id);
    }

    public Orders saveOrder(Orders order) {
        return orderRepo.save(order);
    }

    public void deleteOrder(String id) {
        orderRepo.deleteById(id);
    }
}
