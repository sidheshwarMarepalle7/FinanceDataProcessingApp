package com.FinanceDataProcessingSystem.app.dto;

public class RecordBean {

	int id;

	String title;

	String description;

	String category;

	String type;

	double amount;

	double balance;

	int userId;

	public RecordBean(int id, String title, String description, String category, String type, double amount,
			double balance, int userId) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.category = category;
		this.type = type;
		this.amount = amount;
		this.balance = balance;
		this.userId = userId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

}
