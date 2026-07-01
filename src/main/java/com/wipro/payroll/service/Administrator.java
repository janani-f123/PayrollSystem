package com.wipro.payroll.service;

import java.time.LocalDate;
import java.time.Year;

import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.dao.PayslipDAO;

public class Administrator {
	PayslipDAO payslipDAO = new PayslipDAO();
	public String addPayslip(PayslipBean payslipBean) {
		if(payslipBean==null||payslipBean.getEmpId()==null||payslipBean.getEmpId().trim().isEmpty()||
				payslipBean.getMonth()==null||payslipBean.getYear()==null||payslipBean.getYear().trim().isEmpty()||payslipBean.getMonth().trim().isEmpty()||
				payslipBean.getBasic()==0||payslipBean.getCommutation()==0||payslipBean.getHrAllowance()==0) {
			return "INVALID INPUT";
		}
		String month = LocalDate.now().getMonth().toString();
		String year = Year.now().toString();
		if(!payslipBean.getMonth().equalsIgnoreCase(month)||!payslipBean.getYear().equalsIgnoreCase(year)) {
			return "INVALID MONTH OR YEAR";
		}
		if(payslipDAO.payslipExists(payslipBean.getEmpId(), payslipBean.getMonth(), payslipBean.getYear())) {
			return "ALREADY EXISTS";
		}
		double providentFund = payslipBean.getBasic()*0.12;
		payslipBean.setProvidentFund(providentFund);
		double totalSalary = payslipBean.getBasic() + payslipBean.getCommutation()+payslipBean.getHrAllowance()+payslipBean.getProvidentFund();
		payslipBean.setTotalSalary(totalSalary);
		double incomeTax;
		if (totalSalary > 84000) {
		    incomeTax = totalSalary * 0.3;
		} else if (totalSalary > 42000) {
		    incomeTax = totalSalary * 0.2;
		} else if (totalSalary > 21000) {
		    incomeTax = totalSalary * 0.1;
		} else {
		    incomeTax = 0; 
		}
		payslipBean.setIncomeTax(incomeTax);
		double payableAmount = payslipBean.getTotalSalary()-payslipBean.getIncomeTax()-payslipBean.getProvidentFund();
		payslipBean.setPayableAmount(payableAmount);
		return payslipDAO.createPayslip(payslipBean);
	}
	public PayslipBean viewPayslip(String empId, String month, String year) {
		return payslipDAO.fetchPayslip(empId, month, year);
	}
}
