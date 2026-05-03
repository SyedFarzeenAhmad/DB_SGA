<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Student</title>
    <link rel="stylesheet" href="/css/styles.css" />
</head>
<body>
<div class="container">
    <div class="page">
        <div class="page-header">
            <div>
                <div class="eyebrow">Student Management</div>
                <h1 class="page-title">Add Student</h1>
                <p class="page-subtitle">Create a student profile and optionally assign courses.</p>
            </div>
        </div>

        <form action="/students" method="post" class="form">
            <div class="form-field">
                <label>Name</label>
                <input type="text" name="name" placeholder="Jane Doe" required />
            </div>
            <div class="form-field">
                <label>Email</label>
                <input type="email" name="email" placeholder="jane.doe@example.com" required />
            </div>
            <div class="form-field">
                <label>Course Titles (comma-separated)</label>
                <input type="text" name="courseTitles" placeholder="Mathematics I, Physics I" />
                <div class="note">Optional. Use commas to add multiple courses.</div>
            </div>
            <div class="form-field">
                <label>Course Credits (comma-separated)</label>
                <input type="text" name="courseCredits" placeholder="4, 4" />
                <div class="note">Optional. Missing credits default to 3.</div>
            </div>
            <div class="form-actions">
                <button class="button" type="submit">Save</button>
                <a class="button secondary" href="/students">Cancel</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
