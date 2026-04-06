package com.FinanceDataProcessingSystem.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.FinanceDataProcessingSystem.app.entity.UserMasterBean;
import com.FinanceDataProcessingSystem.app.repository.UserDaoJpa;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	private UserDaoJpa userRepo;

	private String mapRole(int roleId) {

		if (roleId == 1)
			return "ROLE_ADMIN";
		if (roleId == 2)
			return "ROLE_ANALYST";
		if (roleId == 3)
			return "ROLE_VIEWER";

		throw new RuntimeException("Invalid role");
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		UserMasterBean user = userRepo.findByUsername(username);

		if (user == null) {
			throw new UsernameNotFoundException("User not found: " + username);
		}

		return org.springframework.security.core.userdetails.User.withUsername(user.getUsername())
				.password(user.getPassword()).build();
	}
}
