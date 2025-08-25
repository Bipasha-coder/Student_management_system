<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error</title>
<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
<div class="container text-center" style="margin-top: 100px;">
    <h1 class="display-4">Page Not Found</h1>
    <p class="lead">Sorry, the page you are looking for does not exist.</p>
    <a href="${pageContext.request.contextPath}/list" class="btn btn-primary">Go to Homepage</a>
</div>
</body>
</html>
