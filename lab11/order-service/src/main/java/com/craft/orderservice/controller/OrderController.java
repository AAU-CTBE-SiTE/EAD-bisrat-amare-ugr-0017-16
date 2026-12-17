
package com.craft.orderservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.craft.orderservice.model.Orders;
import com.craft.orderservice.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/allorders")
    public List<Orders> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/customer/{customerId}")
    public List<Orders> getOrdersByCustomerId(
            @PathVariable String customerId) {

        return orderService.getOrdersByCustomerId(customerId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Orders> getOrderById(
            @PathVariable String id) {

        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Orders createOrder(@RequestBody Orders order) {
        return orderService.saveOrder(order);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Orders> updateOrder(
            @PathVariable String id,
            @RequestBody Orders order) {

        if (orderService.getOrderById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        order.setId(id);

        return ResponseEntity.ok(orderService.saveOrder(order));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(
            @PathVariable String id) {

        if (orderService.getOrderById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }
}
