package com.FinanceDataProcessingSystem.app.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FinanceDataProcessingSystem.app.dto.RecordBean;
import com.FinanceDataProcessingSystem.app.entity.RecordMasterBean;
import com.FinanceDataProcessingSystem.app.repository.RecordDao;
import com.FinanceDataProcessingSystem.app.repository.RecordDaoJpa;


@Service
public class ViewerService {
	@Autowired
	RecordDao recordDao;

	@Autowired
	RecordDaoJpa recordDaoJpa;

	public List<RecordBean> getAllRecords() {
		List<RecordMasterBean> allRecords = recordDaoJpa.findAll();
		List<RecordBean> recordBeans = new ArrayList<>();

		for (RecordMasterBean recordMasterBean : allRecords) {
			recordBeans.add(new RecordBean(recordMasterBean.getId(), recordMasterBean.getTitle(),
					recordMasterBean.getDescription(), recordMasterBean.getCategory(), recordMasterBean.getType(),
					recordMasterBean.getAmount(), recordMasterBean.getBalance(), recordMasterBean.getUserId()));
		}
		return recordBeans;
	}

	public RecordBean getRecordById(int id) {
		RecordMasterBean recordMasterBean = recordDaoJpa.findById(id).get();
		RecordBean recordBean = new RecordBean(0, recordMasterBean.getTitle(), recordMasterBean.getDescription(),
				recordMasterBean.getCategory(), recordMasterBean.getType(), recordMasterBean.getAmount(),
				recordMasterBean.getBalance(), recordMasterBean.getUserId());
		return recordBean;
	}

}
