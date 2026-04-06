package com.FinanceDataProcessingSystem.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FinanceDataProcessingSystem.app.entity.RecordMasterBean;
import com.FinanceDataProcessingSystem.app.service.AdminService;


@RestController
@RequestMapping("/analyst")
public class AnalystController {

	@Autowired
	AdminService adminService;

	public double getTotalExpense() {
		return 0;
	}
	
	public double getTotalIncome() {
		return 0;
	}
	
	public double getNetProfit() {
		return 0;
	}
	
	public List<RecordMasterBean> monthlySummary() {
		return null;
	}
	
	public List<RecordMasterBean> getAllExpenses() {
		return null;
	}
	
	public List<RecordMasterBean> getAllIncome() {
		return null;
	}
	// Analysis of income records
	public List<RecordMasterBean> getExpenseMoreThanAmount(double amount) {
		return null;
	}
	
	public List<RecordMasterBean> getIncomeMoreThanAmount(double amount) {
		return null;
	}
	
	
	@GetMapping("/summary")
	public String getSummary() {
		return "Analyst: Summary insights";
	}

	@GetMapping("/analyze")
	public String analyzeData() {
		return "Analyst: Data analysis";
	}

}

