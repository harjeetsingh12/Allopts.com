package com.allopts.ottapplication.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.allopts.ottapplication.model.User;
import com.allopts.ottapplication.repository.UserRepository;
@Service
public class CustomUserDetailsService implements UserDetailsService {
	@Autowired
	private UserRepository repo;
	@Override
	public UserDetails loadUserByUsername(String username) {
		User user=	repo.findByUsername(username)
				.orElseThrow(() -> new RuntimeException("User not found"));

		return new org.springframework.security.core.userdetails.User(
				user.getUsername(),
				user.getPassword(), 
				new ArrayList<>());
	}
}
