<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Employee</title>
</head>
<body>

<h1 align="center">Update Employee</h1>

<form action="" method="get" align="center">

<input type="hidden"
name="action"
value="update">

<input type="hidden"
name="id"
value="${emp.id}">

Name:
<input type="text"
name="name"
value="${emp.name}">

<br><br>

Email:
<input type="email"
name="email"
value="${emp.email}">

<br><br>

Salary:
<input type="text"
name="salary"
value="${emp.salary}">

<br><br>

<input type="submit"
value="Update">

</form>

</body>
</html>