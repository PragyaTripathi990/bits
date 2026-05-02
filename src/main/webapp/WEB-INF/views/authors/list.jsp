<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Authors – Library App</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4f8; color: #333; }
        header { background: #1a3c5e; color: #fff; padding: 16px 32px; display: flex; justify-content: space-between; align-items: center; }
        header h1 { font-size: 1.4rem; letter-spacing: 1px; }
        nav a { color: #a8d0f0; text-decoration: none; margin-left: 20px; font-size: 0.95rem; }
        nav a:hover { color: #fff; }
        .container { max-width: 900px; margin: 32px auto; padding: 0 16px; }
        .page-title { font-size: 1.5rem; font-weight: 600; margin-bottom: 20px; color: #1a3c5e; }
        .btn { display: inline-block; padding: 8px 18px; border-radius: 6px; text-decoration: none; font-size: 0.88rem; font-weight: 600; cursor: pointer; border: none; }
        .btn-primary { background: #1a3c5e; color: #fff; }
        .btn-primary:hover { background: #245180; }
        .btn-edit { background: #e8a400; color: #fff; }
        .btn-edit:hover { background: #c98e00; }
        .alert { padding: 12px 18px; border-radius: 6px; margin-bottom: 20px; font-size: 0.92rem; }
        .alert-success { background: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .alert-error   { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 10px rgba(0,0,0,0.07); }
        thead { background: #1a3c5e; color: #fff; }
        th, td { padding: 13px 16px; text-align: left; font-size: 0.92rem; }
        tbody tr:nth-child(even) { background: #f7f9fc; }
        tbody tr:hover { background: #e8f0fe; }
    </style>
</head>
<body>
<header>
    <h1>📚 Library Management</h1>
    <nav>
        <a href="/books">Books</a>
        <a href="/authors">Authors</a>
    </nav>
</header>

<div class="container">
    <div class="page-title">All Authors</div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <div style="margin-bottom:16px;">
        <a href="/authors/new" class="btn btn-primary">+ Add New Author</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>#</th>
                <th>Name</th>
                <th>Nationality</th>
                <th>Birth Year</th>
                <th>Books Count</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="a" items="${authors}" varStatus="s">
                <tr>
                    <td>${s.count}</td>
                    <td><strong>${a.name}</strong></td>
                    <td>${a.nationality}</td>
                    <td>${a.birthYear}</td>
                    <td>${a.books.size()}</td>
                    <td><a href="/authors/${a.id}/edit" class="btn btn-edit">Edit</a></td>
                </tr>
            </c:forEach>
            <c:if test="${empty authors}">
                <tr><td colspan="6" style="text-align:center;padding:30px;color:#888;">No authors found.</td></tr>
            </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
