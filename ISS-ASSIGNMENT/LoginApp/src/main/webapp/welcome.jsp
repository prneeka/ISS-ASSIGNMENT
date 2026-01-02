<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
</head>
<body class="container text-center" style="margin-top:100px;">
    <div class="alert alert-success">
        <h1>Login Successful!</h1>
        <h3>Welcome, <%= session.getAttribute("name") %>!</h3>
    </div>
    <br>
    <a href="LogoutServlet" class="btn btn-danger">Logout</a>
</body>
</html>