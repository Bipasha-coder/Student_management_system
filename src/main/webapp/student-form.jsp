<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Student Management Application</title>
</head>
<body>
    <jsp:include page="header.jsp"></jsp:include>
    <div class="container col-md-5">
        <div class="card">
            <div class="card-body">
                <c:if test="${student != null}">
                    <form action="update" method="post">
                </c:if>
                <c:if test="${student == null}">
                    <form action="insert" method="post">
                </c:if>

                <caption>
                    <h2>
                        <c:if test="${student != null}">
                            Edit Student
                        </c:if>
                        <c:if test="${student == null}">
                            Add New Student
                        </c:if>
                    </h2>
                </caption>

                <c:if test="${student != null}">
                    <input type="hidden" name="id" value="<c:out value='${student.id}' />" />
                </c:if>

                <fieldset class="form-group">
                    <label>Roll Number</label> <input type="text"
                        value="<c:out value='${student.rollNo}' />" class="form-control"
                        name="rollNo" required="required">
                </fieldset>
                
                <fieldset class="form-group">
                    <label>Student Name</label> <input type="text"
                        value="<c:out value='${student.name}' />" class="form-control"
                        name="name" required="required">
                </fieldset>

                <fieldset class="form-group">
                    <label>Student Course</label> <input type="text"
                        value="<c:out value='${student.course}' />" class="form-control"
                        name="course">
                </fieldset>
                
                <fieldset class="form-group">
                    <label>Student Email</label> <input type="email"
                        value="<c:out value='${student.email}' />" class="form-control"
                        name="email">
                </fieldset>
                
                <fieldset class="form-group">
                    <label>Student Contact</label> <input type="text"
                        value="<c:out value='${student.contact}' />" class="form-control"
                        name="contact">
                </fieldset>

                <button type="submit" class="btn btn-success">Save</button>
                </form>
            </div>
        </div>
    </div>
    <jsp:include page="footer.jsp"></jsp:include>
</body>
</html>
