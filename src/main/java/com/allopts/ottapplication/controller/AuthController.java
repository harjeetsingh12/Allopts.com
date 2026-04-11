package com.allopts.ottapplication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.allopts.ottapplication.dto.AuthResponse;
import com.allopts.ottapplication.dto.LoginRequest;
import com.allopts.ottapplication.model.User;
import com.allopts.ottapplication.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	@Autowired
	private AuthService service;

	@PostMapping("/register")
	public String register(@RequestBody User user) {
		return service.register(user);
	}
	@PostMapping("/login")
	public AuthResponse login(@RequestBody LoginRequest request) {
		return service.login(request);
	}

}
