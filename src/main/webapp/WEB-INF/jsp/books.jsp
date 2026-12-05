<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Books" scope="request"/><c:set var="active" value="books" scope="request"/>
<%@ include file="common/header.jsp" %>
<h1>Book Catalogue</h1>
<form class="row panel" method="post" action="/books">
  <input name="title" placeholder="Title" required>
  <input name="author" placeholder="Author" required>
  <input name="isbn" placeholder="ISBN">
  <input name="category" placeholder="Category">
  <input name="copies" type="number" min="1" value="1" style="flex:0 1 90px" aria-label="Copies">
  <button class="btn">Add book</button>
</form>
<form class="row"><input data-filter="#booksTable" placeholder="Search title, author or ISBN..."></form>
<div class="panel"><table id="booksTable">
  <thead><tr><th>Title</th><th>Author</th><th>ISBN</th><th>Category</th><th>Available</th><th></th></tr></thead>
  <tbody><c:forEach var="b" items="${books}">
    <tr><td>${b.title}</td><td>${b.author}</td><td>${b.isbn}</td><td>${b.category}</td><td>${b.availableCopies} / ${b.totalCopies}</td>
      <td><form method="post" action="/books/${b.id}/delete" data-confirm="Remove this book?"><button class="btn danger">Remove</button></form></td></tr>
  </c:forEach></tbody>
</table></div>
<%@ include file="common/footer.jsp" %>
