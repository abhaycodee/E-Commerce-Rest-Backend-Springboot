package com.RestApi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RestApi.Model.Order;


public interface OrderRepository extends JpaRepository<Order,Long> {
	
	// This custom method is required for the "My Orders" feature.
    // SQL Generated: SELECT * FROM orders WHERE user_id = ?	
          List<Order>	findByUserId(Long userId);

}
