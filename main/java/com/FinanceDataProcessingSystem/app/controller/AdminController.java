package com.FinanceDataProcessingSystem.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FinanceDataProcessingSystem.app.dto.RecordBean;
import com.FinanceDataProcessingSystem.app.dto.ResponseBean;
import com.FinanceDataProcessingSystem.app.dto.UserBean;
import com.FinanceDataProcessingSystem.app.entity.UserMasterBean;
import com.FinanceDataProcessingSystem.app.service.AdminService;
import com.FinanceDataProcessingSystem.app.service.ViewerService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	AdminService adminService;
	
	@Autowired
	ViewerService viewerService;

	@PostMapping("/create-record")
	public ResponseBean RecordMasterBean(@RequestBody RecordBean bean) {
		RecordBean recordBean = adminService.createRecord(bean);
		ResponseBean responseBean = new ResponseBean();
		if (recordBean != null) {
			responseBean.setStatus(200);
			responseBean.setMessage("Record created successfully");
			responseBean.setData(recordBean);
		} else {
			responseBean.setStatus(500);
			responseBean.setMessage("Failed to create record");
		}
		return responseBean;
	}

	@PutMapping("/update-record")
	public ResponseBean updateRecord(@RequestBody RecordBean bean) {
		RecordBean recordBean = adminService.updateRecord(bean);
		ResponseBean responseBean = new ResponseBean();
		if (recordBean != null) {
			responseBean.setStatus(200);
			responseBean.setMessage("Record update successfully");
			responseBean.setData(recordBean);
		} else {
			responseBean.setStatus(500);
			responseBean.setMessage("Failed to update record");
		}
		return responseBean;
	}

	@DeleteMapping("/delete-record")
	public ResponseBean deleteRecord(RecordBean bean) {
		boolean isDeleted = adminService.deleteRecord(bean);
		ResponseBean responseBean = new ResponseBean();
		if (isDeleted) {
			responseBean.setStatus(200);
			responseBean.setMessage("Record deleted successfully");
		} else {
			responseBean.setStatus(500);
			responseBean.setMessage("Failed to delete record");
		}
		return responseBean;
	}

	@GetMapping("/get-all-records")
	public ResponseBean getAllRecords() {
		List<RecordBean> recordBeanList = viewerService.getAllRecords();
		ResponseBean responseBean = new ResponseBean();
		if (recordBeanList.isEmpty()) {
			responseBean.setStatus(204);
			responseBean.setMessage("Records not found");
		} else {
			responseBean.setStatus(200);
			responseBean.setMessage("Records fethced successfully");
			responseBean.setData(recordBeanList);
		}
		return responseBean;

	}

	@GetMapping("/get-all-users")
	public ResponseBean getAllUsers() {
		List<UserBean> userBeanList = adminService.getAllUsers();
		ResponseBean responseBean = new ResponseBean();
		if (userBeanList.isEmpty()) {
			responseBean.setStatus(204);
			responseBean.setMessage("Users not found");
		} else {
			responseBean.setStatus(200);
			responseBean.setMessage("Users fethced successfully");
			responseBean.setData(userBeanList);
		}
		return responseBean;
	}

	@DeleteMapping("/delete-user")
	public ResponseBean deleteUser(UserMasterBean bean) {
		boolean hasDeleted = adminService.deleteUser(bean);
		ResponseBean responseBean = new ResponseBean();
		if (hasDeleted) {
			responseBean.setStatus(200);
			responseBean.setMessage("User deleted successfully");
		} else {
			responseBean.setStatus(500);
			responseBean.setMessage("Failed to delete User");
		}
		return responseBean;
	}

}
