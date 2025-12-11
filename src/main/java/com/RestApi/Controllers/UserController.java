package com.RestApi.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.RestApi.Model.Order;
import com.RestApi.Model.Product;
import com.RestApi.Model.User;
import com.RestApi.repository.OrderRepository;
import com.RestApi.repository.ProductRepository;
import com.RestApi.repository.UserRepository;


@RestController
@RequestMapping("/api/user")
public class UserController {
	
	
	@Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private UserRepository userRepository;

    // View all products available for sale
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Place a new order
    @PostMapping("/order")
    public Order placeOrder(@RequestBody Order order, Authentication authentication) {
        // 1. Get the currently logged-in user
        String username = authentication.getName();
        User currentUser = userRepository.findByUsername(username);

        // 2. Fetch product details to calculate price
        Product product = productRepository.findById(order.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 3. Set Order details
        order.setUserId(currentUser.getId());
        order.setTotalPrice(product.getPrice() * order.getQuantity());
        order.setStatus("PENDING");

        return orderRepository.save(order);
    }

    // View ONLY my orders
    @GetMapping("/my-orders")
    public List<Order> getMyOrders(Authentication authentication) {
        String username = authentication.getName();
        User currentUser = userRepository.findByUsername(username);
        
        // This requires the 'findByUserId' method we added to OrderRepository earlier
        return orderRepository.findByUserId(currentUser.getId());
    }
	
	
	
	
	
	

}
