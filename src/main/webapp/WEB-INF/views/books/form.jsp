<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"    uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${empty book.id ? 'Add Book' : 'Edit Book'} – Library App</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4f8; color: #333; }
        header { background: #1a3c5e; color: #fff; padding: 16px 32px; display: flex; justify-content: space-between; align-items: center; }
        header h1 { font-size: 1.4rem; }
        nav a { color: #a8d0f0; text-decoration: none; margin-left: 20px; font-size: 0.95rem; }
        nav a:hover { color: #fff; }
        .container { max-width: 560px; margin: 40px auto; padding: 0 16px; }
        .card { background: #fff; border-radius: 12px; padding: 32px; box-shadow: 0 2px 14px rgba(0,0,0,0.09); }
        .card h2 { font-size: 1.3rem; color: #1a3c5e; margin-bottom: 24px; }
        .form-group { margin-bottom: 18px; }
        label { display: block; font-size: 0.88rem; font-weight: 600; margin-bottom: 6px; color: #444; }
        input[type=text], input[type=number], select {
            width: 100%; padding: 10px 12px; border: 1px solid #ccd6e0;
            border-radius: 6px; font-size: 0.93rem; transition: border 0.2s;
        }
        input:focus, select:focus { outline: none; border-color: #1a3c5e; }
        .error { color: #c0392b; font-size: 0.82rem; margin-top: 4px; }
        .btn-row { display: flex; gap: 12px; margin-top: 24px; }
        .btn { padding: 10px 22px; border-radius: 6px; font-size: 0.92rem; font-weight: 600; cursor: pointer; border: none; text-decoration: none; }
        .btn-primary { background: #1a3c5e; color: #fff; }
        .btn-primary:hover { background: #245180; }
        .btn-secondary { background: #e0e7ef; color: #333; }
        .btn-secondary:hover { background: #c8d5e3; }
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
    <div class="card">
        <h2>${empty book.id ? 'Add New Book' : 'Edit Book'}</h2>

        <c:choose>
            <c:when test="${empty book.id}">
                <form:form modelAttribute="book" action="/books" method="post">
            </c:when>
            <c:otherwise>
                <form:form modelAttribute="book" action="/books/${book.id}/update" method="post">
            </c:otherwise>
        </c:choose>

            <div class="form-group">
                <label>Title</label>
                <form:input path="title" placeholder="Enter book title"/>
                <form:errors path="title" cssClass="error"/>
            </div>

            <div class="form-group">
                <label>Genre</label>
                <form:input path="genre" placeholder="e.g. Fiction, Science"/>
                <form:errors path="genre" cssClass="error"/>
            </div>

            <div class="form-group">
                <label>Publication Year</label>
                <form:input path="publicationYear" type="number" placeholder="e.g. 2001"/>
                <form:errors path="publicationYear" cssClass="error"/>
            </div>

            <div class="form-group">
                <label>Author</label>
                <select name="authorId" required>
                    <option value="">-- Select Author --</option>
                    <c:forEach var="a" items="${authors}">
                        <option value="${a.id}"
                            <c:if test="${book.author != null && book.author.id == a.id}">selected</c:if>>
                            ${a.name}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="btn-row">
                <button type="submit" class="btn btn-primary">
                    ${empty book.id ? 'Save Book' : 'Update Book'}
                </button>
                <a href="/books" class="btn btn-secondary">Cancel</a>
            </div>

        </form:form>
    </div>
</div>
</body>
</html>
