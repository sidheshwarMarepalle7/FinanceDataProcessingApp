package com.FinanceDataProcessingSystem.app.repository;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.FinanceDataProcessingSystem.app.dto.RecordBean;
import com.FinanceDataProcessingSystem.app.entity.RecordMasterBean;

@Repository
public class RecordDao {

	@Autowired
	SessionFactory sessionFactory;

	public RecordMasterBean createRecord(RecordBean recordBean) {
			RecordMasterBean recordMasterBean = new RecordMasterBean((Integer) null, recordBean.getTitle(),
				recordBean.getDescription(), recordBean.getCategory(), recordBean.getType(), recordBean.getAmount(),
				recordBean.getBalance(), recordBean.getUserId());

		try {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			session.save(recordMasterBean);
			tx.commit();
		} catch (Exception e) {
			recordMasterBean = null;
		}
		return recordMasterBean;
	}

	public RecordMasterBean updateRecord(RecordBean recordBean) {
		RecordMasterBean recordMasterBean = new RecordMasterBean((Integer) null, recordBean.getTitle(),
				recordBean.getDescription(), recordBean.getCategory(), recordBean.getType(), recordBean.getAmount(),
				recordBean.getBalance(), recordBean.getUserId());

		try {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			session.update(recordMasterBean);
			tx.commit();
		} catch (Exception e) {
			recordMasterBean = null;
		}
		return recordMasterBean;
	}

	public boolean deleteRecord(RecordBean bean) {
		boolean status = true;
		try {
			Session session = sessionFactory.openSession();
			Transaction tx = session.beginTransaction();
			session.delete(bean);
			tx.commit();
		} catch (Exception e) {
			status = false;
		}
		return status;
	}

	

}
