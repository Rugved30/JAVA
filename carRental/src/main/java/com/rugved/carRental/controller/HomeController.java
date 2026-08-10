package com.rugved.carRental.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	@GetMapping("/hello")
	public String hello() {
		return "Hello world!";
	}
	
	@GetMapping("/rentalCars")
	public String cars() {
		return "5 cars available";
	}
}
