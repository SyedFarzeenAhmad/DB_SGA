<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Students</title>
    <link rel="stylesheet" href="/css/styles.css" />
</head>
<body>
<div class="container">
    <div class="page">
        <div class="page-header">
            <div>
                <div class="eyebrow">Student Management</div>
                <h1 class="page-title">Students</h1>
                <p class="page-subtitle">Track student profiles and the courses they are enrolled in.</p>
            </div>
            <div class="header-actions">
                <a class="button" href="/students/new">Add Student</a>
            </div>
        </div>

        <c:if test="${empty students}">
            <div class="empty-state">
                <h2>No students yet</h2>
                <p>Add your first student to start managing courses.</p>
                <a class="button" href="/students/new">Create Student</a>
            </div>
        </c:if>

        <c:if test="${not empty students}">
            <table class="table">
                <thead>
                <tr>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Courses</th>
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="student" items="${students}">
                    <tr>
                        <td>${student.name}</td>
                        <td>${student.email}</td>
                        <td>
                            <c:if test="${empty student.courses}">
                                <span class="muted">No courses</span>
                            </c:if>
                            <c:forEach var="course" items="${student.courses}">
                                <span class="badge">${course.title} • ${course.credits} cr</span>
                            </c:forEach>
                        </td>
                        <td class="actions">
                            <a class="link" href="/students/${student.id}/edit">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:if>
    </div>
</div>
</body>
</html>
