<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student Management System</title>
</head>
<body>
    <jsp:include page="header.jsp"></jsp:include>
    <div class="row">
        <div class="container">
            <h3 class="text-center">List of Students</h3>
            <hr>
            <div class="container text-left">
                <a href="<%=request.getContextPath()%>/new" class="btn btn-success">Add New Student</a>
            </div>
            <br>
            
            <!-- Search Form -->
            <div class="container">
                <form action="search" method="get" class="form-inline">
                    <div class="form-group mx-sm-3 mb-2">
                        <input type="text" name="searchQuery" class="form-control" placeholder="Search by Name, Course, Roll No" value="<c:out value='${searchQuery}'/>">
                    </div>
                    <button type="submit" class="btn btn-primary mb-2">Search</button>
                </form>
            </div>
            
            <table class="table table-bordered">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Roll No</th>
                        <th>Name</th>
                        <th>Course</th>
                        <th>Email</th>
                        <th>Contact</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="student" items="${listStudent}">
                        <tr>
                            <td><c:out value="${student.id}" /></td>
                            <td><c:out value="${student.rollNo}" /></td>
                            <td><c:out value="${student.name}" /></td>
                            <td><c:out value="${student.course}" /></td>
                            <td><c:out value="${student.email}" /></td>
                            <td><c:out value="${student.contact}" /></td>
                            <td>
                                <a href="edit?id=<c:out value='${student.id}' />" class="btn btn-sm btn-info">Edit</a>
                                &nbsp;&nbsp;&nbsp;&nbsp;
                                <a href="delete?id=<c:out value='${student.id}' />" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure you want to delete this student?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
    <jsp:include page="footer.jsp"></jsp:include>
</body>
</html>
