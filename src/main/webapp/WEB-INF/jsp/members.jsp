<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Members" scope="request"/><c:set var="active" value="members" scope="request"/>
<%@ include file="common/header.jsp" %>
<h1>Members</h1>
<form class="row panel" method="post" action="/members">
  <input name="name" placeholder="Name" required>
  <input name="email" type="email" placeholder="Email">
  <input name="phone" placeholder="Phone">
  <button class="btn">Add member</button>
</form>
<form class="row"><input data-filter="#membersTable" placeholder="Search members..."></form>
<div class="panel"><table id="membersTable">
  <thead><tr><th>Name</th><th>Email</th><th>Phone</th><th></th></tr></thead>
  <tbody><c:forEach var="m" items="${members}">
    <tr><td>${m.name}</td><td>${m.email}</td><td>${m.phone}</td>
      <td><form method="post" action="/members/${m.id}/delete" data-confirm="Remove this member?"><button class="btn danger">Remove</button></form></td></tr>
  </c:forEach></tbody>
</table></div>
<%@ include file="common/footer.jsp" %>
