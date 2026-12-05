<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Issue / Return" scope="request"/><c:set var="active" value="loans" scope="request"/>
<%@ include file="common/header.jsp" %>
<h1>Issue &amp; Return</h1>
<p class="hint">Loans last 14 days. Late returns are fined Rs 5 per day.</p>
<form class="row panel" method="post" action="/loans">
  <select name="bookId" required><option value="">Choose a book</option>
    <c:forEach var="b" items="${books}"><option value="${b.id}">${b.title} (${b.availableCopies} left)</option></c:forEach></select>
  <select name="memberId" required><option value="">Choose a member</option>
    <c:forEach var="m" items="${members}"><option value="${m.id}">${m.name}</option></c:forEach></select>
  <button class="btn">Issue book</button>
</form>
<div class="panel"><table>
  <thead><tr><th>Book</th><th>Member</th><th>Issued</th><th>Due</th><th>Status</th><th>Fine (Rs)</th><th></th></tr></thead>
  <tbody><c:forEach var="l" items="${loans}">
    <tr><td>${l.book.title}</td><td>${l.member.name}</td><td>${l.issueDate}</td><td>${l.dueDate}</td>
      <td><span class="badge ${l.returned ? 'returned' : (l.overdue ? 'overdue' : 'issued')}">${l.returned ? 'Returned' : (l.overdue ? 'Overdue' : 'Issued')}</span></td>
      <td>${l.fine}</td>
      <td><c:if test="${not l.returned}"><form method="post" action="/loans/${l.id}/return"><button class="btn ghost">Return</button></form></c:if></td></tr>
  </c:forEach></tbody>
</table></div>
<%@ include file="common/footer.jsp" %>
