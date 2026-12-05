<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Dashboard" scope="request"/><c:set var="active" value="home" scope="request"/>
<%@ include file="common/header.jsp" %>
<h1>Library Control Center</h1>
<div class="stats">
  <div class="panel stat"><small>Titles</small><b>${bookCount}</b></div>
  <div class="panel stat"><small>Members</small><b>${memberCount}</b></div>
  <div class="panel stat"><small>Issued now</small><b>${issuedCount}</b></div>
  <div class="panel stat danger"><small>Overdue</small><b>${overdueCount}</b></div>
</div>
<h2>Recent loans</h2>
<div class="panel"><table>
  <thead><tr><th>Book</th><th>Member</th><th>Due</th><th>Status</th></tr></thead>
  <tbody><c:forEach var="l" items="${recent}">
    <tr><td>${l.book.title}</td><td>${l.member.name}</td><td>${l.dueDate}</td>
      <td><span class="badge ${l.returned ? 'returned' : (l.overdue ? 'overdue' : 'issued')}">${l.returned ? 'Returned' : (l.overdue ? 'Overdue' : 'Issued')}</span></td></tr>
  </c:forEach></tbody>
</table></div>
<%@ include file="common/footer.jsp" %>
