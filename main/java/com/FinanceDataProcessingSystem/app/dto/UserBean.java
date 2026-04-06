package com.FinanceDataProcessingSystem.app.dto;

public class UserBean {

	int is;

	String username;

	String password;

	String role;

	public UserBean() {

	}

	public UserBean(int is, String username, String password, String role) {
		super();
		this.is = is;
		this.username = username;
		this.password = password;
		this.role = role;
	}

	public int getIs() {
		return is;
	}

	public void setIs(int is) {
		this.is = is;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

}
