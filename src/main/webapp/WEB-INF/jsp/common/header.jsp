<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1">
  <title>${pageTitle} | Shelfwise</title>
  <link href="https://fonts.googleapis.com/css2?family=Orbitron:wght@500;700&family=Rajdhani:wght@400;600&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="/css/style.css">
  <script src="/js/app.js" defer></script>
</head>
<body>
<header class="nav">
  <a class="brand" href="/">SHELFWISE</a>
  <nav>
    <a href="/" class="${active == 'home' ? 'active' : ''}">Dashboard</a>
    <a href="/books" class="${active == 'books' ? 'active' : ''}">Books</a>
    <a href="/members" class="${active == 'members' ? 'active' : ''}">Members</a>
    <a href="/loans" class="${active == 'loans' ? 'active' : ''}">Issue / Return</a>
    <a href="/react/index.html">React View</a>
  </nav>
</header>
<main class="container">
  <c:if test="${not empty msg}"><div class="alert">${msg}</div></c:if>
  <c:if test="${not empty err}"><div class="alert err">${err}</div></c:if>
