package com.RestApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.RestApi.Model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	
	
	// Spring Data JPA automatically generates the SQL for this:
    // SELECT * FROM users WHERE username = ?
    User findByUsername(String username);
}
