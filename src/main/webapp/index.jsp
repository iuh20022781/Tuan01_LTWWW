<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Menu Test</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles/base.css">
</head>
<body>
<main class="container">
    <h2 class="h-title">Menu test</h2>
    <ul class="menu mt-16">
        <li><a href="<%= request.getContextPath() %>/bai2">Bài 2 - text/html</a></li>
        <li><a href="<%= request.getContextPath() %>/bai3">Bài 3 - application/json</a></li>
        <li><a href="<%= request.getContextPath() %>/bai4">Bài 4 - init-param &amp; context-param</a></li>
        <li><a href="<%= request.getContextPath() %>/register.html">Bài 5 - Form GET/POST</a></li>
    </ul>
</main>
</body>
</html>
