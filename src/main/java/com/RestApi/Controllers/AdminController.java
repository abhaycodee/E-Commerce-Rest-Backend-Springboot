package com.RestApi.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.RestApi.CustomException.ProductNotFoundException;
import com.RestApi.Model.Order;
import com.RestApi.Model.Product;
import com.RestApi.repository.OrderRepository;
import com.RestApi.repository.ProductRepository;

import jakarta.validation.Valid;

import java.util.List;



@RestController
@RequestMapping("/api/admin")
public class AdminController {
	
	
	
	
	
	@Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    // Add a new product
    @PostMapping("/products")
    public Product addProduct(@Valid @RequestBody Product product) {
        return productRepository.save(product);
    }

    // Update an existing product
    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        
        product.setName(productDetails.getName());
        product.setPrice(productDetails.getPrice());
        product.setDescription(productDetails.getDescription());
        System.out.println("Product update sucessfully having id ="+id);
        
        return productRepository.save(product);
    }

    // Delete a product
    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable Long id) throws ProductNotFoundException {
    	
    	if(productRepository.existsById(id)==false)
    	{
 	 throw new ProductNotFoundException("Product not found with given id ...");
    	}
    	
        productRepository.deleteById(id);
        System.out.println("Product deleted sucessfully having product id = "+id);
        return "Product deleted successfully";
    }

    // View ALL orders from all users
    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
	
	
	
	
 // 👇 NEW: Bulk Add (Accepts a LIST of products)
    @PostMapping("/products/bulk")
    public List<Product> addBulkProducts(@RequestBody List<Product> products) {
        return productRepository.saveAll(products);
    }
	

}
