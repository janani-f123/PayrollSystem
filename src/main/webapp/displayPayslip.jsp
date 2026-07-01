<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.wipro.payroll.bean.PayslipBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Payslip</title>
</head>
<body>
	<%
	String message = (String) request.getAttribute("message");
	PayslipBean payslipBean = (PayslipBean) request.getAttribute("payslipBean");
	if (message != null) {
	%>
	<h1><%=message%></h1>
	<%
	} else {
	%>
	<h1>Payslip</h1>
	<p>
		Employee ID:
		<%=payslipBean.getEmpId()%></p>
	<p>
		Month:
		<%=payslipBean.getMonth()%></p>
	<p>
		Year:
		<%=payslipBean.getYear()%></p>
	<p>
		Basic Salary:
		<%=payslipBean.getBasic()%></p>
	<p>
		Commutation:
		<%=payslipBean.getCommutation()%></p>
	<p>
		HR Allowance:
		<%=payslipBean.getHrAllowance()%></p>
	<p>
		Provident Fund:
		<%=payslipBean.getProvidentFund()%></p>
	<p>
		Total Salary:
		<%=payslipBean.getTotalSalary()%></p>
	<p>
		Income Tax:
		<%=payslipBean.getIncomeTax()%></p>
	<p>
		Payable Amount:
		<%=payslipBean.getPayableAmount()%></p>
	<%
	}
	%>
</body>
</html>