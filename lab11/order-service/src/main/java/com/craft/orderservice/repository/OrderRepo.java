
package com.craft.orderservice.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.craft.orderservice.model.Orders;

public interface OrderRepo extends MongoRepository<Orders, String> {

    List<Orders> findByCustomerId(String customerId);
}
