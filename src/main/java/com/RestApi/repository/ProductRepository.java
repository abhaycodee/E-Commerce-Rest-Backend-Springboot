package com.RestApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RestApi.Model.Product;

public interface ProductRepository extends JpaRepository<Product,Long> {

	// JpaRepository provides save(), findAll(), findById(), deleteById() automatically.
	
	
}
