package com.FinanceDataProcessingSystem.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FinanceDataProcessingSystem.app.dto.AuthRequest;
import com.FinanceDataProcessingSystem.app.dto.ResponseBean;
import com.FinanceDataProcessingSystem.app.jwt.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/login")
	public ResponseBean login(@RequestBody AuthRequest request) {
		ResponseBean response = new ResponseBean();
		try {
			Authentication auth = authManager
					.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

			if (auth.isAuthenticated()) {
				String token = jwtUtil.generateToken(request.getUsername());
				response.setStatus(200);
				response.setMessage("Login successful");
				response.setData(token);
				return response;
			}
			response.setStatus(401);
			response.setMessage("Invalid credentials");
			response.setData(null);
			return response;
		} catch (Exception e) {
			response.setStatus(401);
			response.setMessage("Authentication failed: " + e.getMessage());
			response.setData(null);
			return response;
		}
	}
}

