package com.FinanceDataProcessingSystem.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FinanceDataProcessingSystem.app.entity.RecordMasterBean;

public interface RecordDaoJpa extends JpaRepository<RecordMasterBean, Integer> {

}
