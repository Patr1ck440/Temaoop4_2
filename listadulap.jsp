<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page session="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lista Dulapuri</title>
</head>
<body>

<a href="create">Create dulap</a>
<br/><br/>

<h3>Lista de dulapuri:</h3>

<table border="1">
<tr>
	<th>Idx</th>
	<th>ID</th>
	<th>Culoare</th>
	<th>Sertare</th>
	<th>Detalii</th>
	
</tr>

<c:forEach var="d" items="${listaDulap}" varStatus="idx">
<tr>
	<td>${idx.index}</td>
	<td>${d.id}</td>
	<td>${d.culoare}</td>
	<td>
		${d.sertare}
		
		<c:if test="${d.sertare > 5}">
			&nbsp; (Mulți sertare)
		</c:if>
	</td>

	<td><a href="dulap?id=${d.id}">Detalii</a></td>
	
</tr>
</c:forEach>

</table>

</body>
</html>
