<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Management System</title>
<link rel="stylesheet"
    href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css"
    xintegrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T"
    crossorigin="anonymous">
</head>
<body>

    <header>
        <nav class="navbar navbar-expand-md navbar-dark"
            style="background-color: #007bff">
            <div>
                <a href="<%=request.getContextPath()%>/list" class="navbar-brand"> Student Management System </a>
            </div>

            <ul class="navbar-nav ml-auto">
                 <% if (session != null && session.getAttribute("admin") != null) { %>
                    <li><a href="<%=request.getContextPath()%>/logout" class="nav-link">Logout</a></li>
                 <% } %>
            </ul>
        </nav>
    </header>
    <br>
