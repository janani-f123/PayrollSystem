<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error</title>
</head>
<body>
<% String message = (String) request.getAttribute("message"); %>
<h1>Error! Please try again!</h1>
<h4><%= message %></h4>
</body>
</html>