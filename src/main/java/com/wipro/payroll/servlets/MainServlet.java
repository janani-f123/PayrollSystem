package com.wipro.payroll.servlets;
import java.io.IOException;

import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Administrator admin = new Administrator();
	public String generatePayslip(HttpServletRequest request) {
		PayslipBean payslipBean = new PayslipBean();
		payslipBean.setEmpId(request.getParameter("empid"));
		payslipBean.setMonth(request.getParameter("month"));
		payslipBean.setYear(request.getParameter("year"));
		payslipBean.setBasic(Double.valueOf(request.getParameter("basic")));
		payslipBean.setCommutation(Double.valueOf(request.getParameter("commutation")));
		payslipBean.setHrAllowance(Double.valueOf(request.getParameter("hrallowance")));
		return admin.addPayslip(payslipBean);
	}
	public PayslipBean viewPayslip(HttpServletRequest request) {
		String empId = request.getParameter("empid");
		String month = request.getParameter("month");
		String year = request.getParameter("year");
		return admin.viewPayslip(empId, month, year);
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation = request.getParameter("operation");
		if("generate".equals(operation)) {
			String message = generatePayslip(request);
		    if(message.equals("FAIL")||message.equals("INVALID INPUT")||message.equals("INVALID MONTH OR YEAR")||message.equals("ALREADY EXISTS")) {
		    	request.setAttribute("message", message);
		    	RequestDispatcher rd = request.getRequestDispatcher("error.jsp");
		    	rd.forward(request, response);
		    }else {
		    	response.sendRedirect("success.html");
		    }
		}
		if("view".equals(operation)) {
			PayslipBean payslipBean = viewPayslip(request);
			if(payslipBean!=null){
				request.setAttribute("payslipBean", payslipBean);
			}else {
				request.setAttribute("message", "No matching records exists! Please try again!");
			}
			RequestDispatcher rd = request.getRequestDispatcher("displayPayslip.jsp");
	    	rd.forward(request, response);
		}
	}

}
