<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <link rel="stylesheet" href="/css/styles.css" />
</head>
<body>
<div class="container">
    <div class="page error-card">
        <div class="page-header">
            <div>
                <div class="eyebrow">System Alert</div>
                <h1 class="page-title">Something went wrong</h1>
                <p class="page-subtitle">Please review the details and try again.</p>
            </div>
        </div>
        <p class="error">${errorMessage}</p>
        <div class="form-actions">
            <a class="button" href="/students">Back to Students</a>
        </div>
    </div>
</div>
</body>
</html>
