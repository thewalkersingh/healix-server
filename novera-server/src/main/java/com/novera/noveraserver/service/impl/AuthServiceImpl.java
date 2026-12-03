package com.novera.noveraserver.service.impl;

import com.novera.noveraserver.dto.auth.AuthResponse;
import com.novera.noveraserver.dto.auth.LoginRequest;
import com.novera.noveraserver.model.User;
import com.novera.noveraserver.repository.UserRepository;
import com.novera.noveraserver.security.JwtService;
import com.novera.noveraserver.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
	
	private final AuthenticationManager authenticationManager;
	private final UserRepository userRepository;
	private final JwtService jwtService;
	
	public AuthServiceImpl(AuthenticationManager authenticationManager, UserRepository userRepository,
		JwtService jwtService) {
		this.authenticationManager = authenticationManager;
		this.userRepository = userRepository;
		this.jwtService = jwtService;
	}
	
	public AuthResponse login(LoginRequest request) {
		Authentication authentication = authenticationManager.authenticate(
			new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		
		User user = userRepository.findByUsername(request.getUsername()).orElseThrow();
		String token = jwtService.generateToken(user.getUsername());
		
		return new AuthResponse(token, user.getUsername(), user.getRole().name());
	}
	
}