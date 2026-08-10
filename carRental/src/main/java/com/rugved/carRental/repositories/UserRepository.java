package com.rugved.carRental.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rugved.carRental.model.User;

public interface UserRepository extends JpaRepository<User, String> {
	
}
