package com.wipro.payroll.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.util.HibernateUtil;

public class PayslipDAO {
	SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
	Session session;
	public String createPayslip(PayslipBean payslipBean) {
		session = sessionFactory.openSession();
		session.getTransaction().begin();
		try {
		session.persist(payslipBean);
		return "SUCCESS";
		}catch(Exception e) {
			return "FAIL";
		}finally {
			session.getTransaction().commit();
			session.close();
		}
	}
	public PayslipBean fetchPayslip(String empId, String month, String year) {
	    session = sessionFactory.openSession();
	        session.beginTransaction();
	        String hql = "FROM PayslipBean WHERE empId = :empId AND month = :month AND year = :year";
	        PayslipBean payslipBean = session.createQuery(hql, PayslipBean.class)
	                .setParameter("empId", empId)
	                .setParameter("month", month)
	                .setParameter("year", year)
	                .uniqueResult();
	        session.getTransaction().commit();
	        session.close();
	        return payslipBean;
	}	
	public boolean payslipExists(String empId, String month, String year) {
		if(fetchPayslip(empId,month,year)!=null) {
			return true;
		}else {
			return false;
		}
	}
}
