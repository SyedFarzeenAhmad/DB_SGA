<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Student</title>
    <link rel="stylesheet" href="/css/styles.css" />
</head>
<body>
<div class="container">
    <div class="page">
        <div class="page-header">
            <div>
                <div class="eyebrow">Student Management</div>
                <h1 class="page-title">Edit Student</h1>
                <p class="page-subtitle">Update the student profile and course assignments.</p>
            </div>
        </div>

        <form action="/students/${student.id}" method="post" class="form">
            <div class="form-field">
                <label>Name</label>
                <input type="text" name="name" value="${student.name}" required />
            </div>
            <div class="form-field">
                <label>Email</label>
                <input type="email" name="email" value="${student.email}" required />
            </div>
            <div class="form-field">
                <label>Course Titles (comma-separated)</label>
                <input type="text" name="courseTitles" value="${courseTitles}" />
                <div class="note">Leave empty to keep existing courses.</div>
            </div>
            <div class="form-field">
                <label>Course Credits (comma-separated)</label>
                <input type="text" name="courseCredits" value="${courseCredits}" />
                <div class="note">Leave empty to keep existing courses.</div>
            </div>
            <div class="form-actions">
                <button class="button" type="submit">Update</button>
                <a class="button secondary" href="/students">Cancel</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
