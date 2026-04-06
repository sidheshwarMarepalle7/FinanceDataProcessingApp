package com.FinanceDataProcessingSystem.app.dto;

import org.springframework.stereotype.Component;

@Component
public class ResponseBean {

	int status;

	String message;

	Object data;

	public ResponseBean() {
		// TODO Auto-generated constructor stub
	}

	public ResponseBean(int status, String message, Object data) {
		super();
		this.status = status;
		this.message = message;
		this.data = data;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Object getData() {
		return data;
	}

	public void setData(Object data) {
		this.data = data;
	}

}
