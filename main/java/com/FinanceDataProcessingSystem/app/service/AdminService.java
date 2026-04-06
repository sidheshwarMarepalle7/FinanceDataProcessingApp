package com.FinanceDataProcessingSystem.app.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FinanceDataProcessingSystem.app.dto.RecordBean;
import com.FinanceDataProcessingSystem.app.dto.UserBean;
import com.FinanceDataProcessingSystem.app.entity.RecordMasterBean;
import com.FinanceDataProcessingSystem.app.entity.UserMasterBean;
import com.FinanceDataProcessingSystem.app.repository.RecordDao;
import com.FinanceDataProcessingSystem.app.repository.RecordDaoJpa;
import com.FinanceDataProcessingSystem.app.repository.UserDaoJpa;

@Service
public class AdminService {

	@Autowired
	RecordDao recordDao;

	@Autowired
	RecordDaoJpa adminDaoJpa;

	@Autowired
	UserDaoJpa userDaoJpa;

	public RecordBean createRecord(RecordBean bean) {
		RecordMasterBean recordMasterBean = recordDao.createRecord(bean);
		RecordBean recordBean = new RecordBean(0, recordMasterBean.getTitle(), recordMasterBean.getDescription(),
				recordMasterBean.getCategory(), recordMasterBean.getType(), recordMasterBean.getAmount(),
				recordMasterBean.getBalance(), recordMasterBean.getUserId());

		return recordBean;
	}

	public RecordBean updateRecord(RecordBean bean) {
		RecordMasterBean recordMasterBean = recordDao.updateRecord(bean);
		RecordBean recordBean = new RecordBean(0, recordMasterBean.getTitle(), recordMasterBean.getDescription(),
				recordMasterBean.getCategory(), recordMasterBean.getType(), recordMasterBean.getAmount(),
				recordMasterBean.getBalance(), recordMasterBean.getUserId());
		return recordBean;
	}

	public boolean deleteRecord(RecordBean id) {
		return recordDao.deleteRecord(id);
	}

	public List<UserBean> getAllUsers() {
		List<UserMasterBean> allUsers = userDaoJpa.findAll();
		List<UserBean> userBeans = new ArrayList<>();
		for (UserMasterBean userMasterBean : allUsers) {
			userBeans.add(new UserBean(userMasterBean.getId(), userMasterBean.getUsername(),
					userMasterBean.getPassword(), userMasterBean.getRole()));
		}
		return userBeans;
	}

	public boolean deleteUser(UserMasterBean userMasterBean) {
		boolean status = true;
		try {
			userDaoJpa.delete(userMasterBean);
		} catch (Exception e) {
			status = false;
		}
		return status;
	}

}
