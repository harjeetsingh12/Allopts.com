package com.allopts.ottapplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.allopts.ottapplication.dto.AuthResponse;
import com.allopts.ottapplication.dto.LoginRequest;
import com.allopts.ottapplication.model.User;
import com.allopts.ottapplication.repository.UserRepository;
import com.allopts.ottapplication.utility.JwtUtil;

@Service
public class AuthService {

	@Autowired
	private UserRepository repo;

	@Autowired
	private JwtUtil jwtUtil;

	public AuthResponse login(LoginRequest request) {

		User user = repo.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));


		if(!user.getPassword().equals(request.getPassword())) {
			throw new RuntimeException("Invalid password");
		}

		String token = jwtUtil.generateTken(user.getUsername());
		return new AuthResponse(token);
	}

	public String register(User user) {
		repo.save(user);
		return "User registered";
	}
}
