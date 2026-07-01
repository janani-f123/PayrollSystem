<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Generate Payslip</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="generate">
<p>Employee ID: <input type="text" name="empid"></p>
<p>Month: <input type="text" name="month"></p>
<p>Year: <input type="text" name="year"></p>
<p>Basic Salary: <input type="number" name="basic"></p>
<p>Commutation: <input type="number" name="commutation"></p>
<p>HR Allowance: <input type="number" name="hrallowance"></p>
<button type="submit" >Generate</button>
</form>
</body>
</html>