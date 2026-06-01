<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core"
prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee List</title>

<style>

table{
width:80%;
margin:auto;
border-collapse:collapse;
}

th,td{
padding:10px;
border:1px solid black;
text-align:center;
}

a{
text-decoration:none;
padding:5px 10px;
background:blue;
color:white;
}

</style>

</head>
<body>

<h1 align="center">Employee Management</h1>

<div align="center">
<a href="?action=new">Add Employee</a>
</div>

<br>

<table>

<tr>
<th>ID</th>
<th>Name</th>
<th>Email</th>
<th>Salary</th>
<th>Action</th>
</tr>

<c:forEach var="e" items="${list}">

<tr>

<td>${e.id}</td>
<td>${e.name}</td>
<td>${e.email}</td>
<td>${e.salary}</td>

<td>

<a href="?action=edit&id=${e.id}">
Edit
</a>

<a href="?action=delete&id=${e.id}">
Delete
</a>

</td>

</tr>

</c:forEach>

</table>

</body>
</html>