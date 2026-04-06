package com.FinanceDataProcessingSystem.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FinanceDataProcessingSystem.app.entity.UserMasterBean;

public interface UserDaoJpa extends JpaRepository<UserMasterBean, Integer> {

	UserMasterBean findByUsername(String username);

}
