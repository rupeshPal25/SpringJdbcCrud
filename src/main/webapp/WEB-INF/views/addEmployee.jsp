<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, sans-serif;
}

body{
    background:#f4f6f9;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.container{
    width:400px;
    background:white;
    padding:30px;
    border-radius:10px;
    box-shadow:0px 0px 10px rgba(0,0,0,0.2);
}

h1{
    text-align:center;
    margin-bottom:25px;
    color:#333;
}

.input-group{
    margin-bottom:20px;
}

label{
    display:block;
    margin-bottom:8px;
    font-weight:bold;
    color:#555;
}

input[type="text"],
input[type="email"]{
    width:100%;
    padding:10px;
    border:1px solid #ccc;
    border-radius:5px;
    outline:none;
    font-size:15px;
}

input[type="text"]:focus,
input[type="email"]:focus{
    border-color:#007bff;
}

button{
    width:100%;
    padding:12px;
    background:#007bff;
    border:none;
    color:white;
    font-size:16px;
    border-radius:5px;
    cursor:pointer;
    transition:0.3s;
}

button:hover{
    background:#0056b3;
}

.back{
    text-align:center;
    margin-top:15px;
}

.back a{
    text-decoration:none;
    color:#007bff;
    font-weight:bold;
}

</style>

</head>
<body>

<div class="container">

<h1>Add Employee</h1>

<form action="" method="get">

    <input type="hidden" name="action" value="insert">

    <div class="input-group">
        <label>Name</label>
        <input type="text" name="name" required>
    </div>

    <div class="input-group">
        <label>Email</label>
        <input type="email" name="email" required>
    </div>

    <div class="input-group">
        <label>Salary</label>
        <input type="text" name="salary" required>
    </div>

    <button type="submit">Save Employee</button>

</form>

<div class="back">
    <a href="?">← Back to Employee List</a>
</div>

</div>

</body>
</html>