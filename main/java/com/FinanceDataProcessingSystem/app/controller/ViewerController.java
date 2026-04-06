package com.FinanceDataProcessingSystem.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FinanceDataProcessingSystem.app.dto.RecordBean;
import com.FinanceDataProcessingSystem.app.dto.ResponseBean;
import com.FinanceDataProcessingSystem.app.service.AdminService;
import com.FinanceDataProcessingSystem.app.service.ViewerService;

@RestController
@RequestMapping("/viewer")
public class ViewerController {

	@Autowired
	AdminService adminService;

	@Autowired
	ViewerService viewerService;

	@GetMapping("/all-records")
	public ResponseBean viewRecords() {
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

	@GetMapping("/record/{id}")
	public ResponseBean viewRecordById(@PathVariable int id) {
		RecordBean recordBean = viewerService.getRecordById(id);
		ResponseBean responseBean = new ResponseBean();
		if (recordBean == null) {
			responseBean.setStatus(204);
			responseBean.setMessage("Record not found");
			return responseBean;

		} else {
			responseBean.setStatus(200);
			responseBean.setMessage("Record fethced successfully");
			responseBean.setData(recordBean);
			return responseBean;
		}
	}
}
