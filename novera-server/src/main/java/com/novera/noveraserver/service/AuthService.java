package com.novera.noveraserver.service;

import com.novera.noveraserver.dto.auth.AuthResponse;
import com.novera.noveraserver.dto.auth.LoginRequest;

public interface AuthService {
	
	AuthResponse login(LoginRequest request);
	
}