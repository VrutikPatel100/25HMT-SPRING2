<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>STUDENT INFO </title>
</head>

<h2 align="center">STUDENT INFO...</h2>
<body>

	<table align="center" border="1">
	
		<thead class="table-dark">
			<tr>
				<th>FIRST NAME</th>
				<th>EMAIL</th>
				<th>PASSWORD</th>
				<th>GENDER</th>
				<th>ADDRESS</th>
				<th>HOBBY</th>
				<th>CITY</th>
				<th>PINCODE</th>
			</tr>
		</thead>
		
		<tbody>
			<c:forEach items="${allStudent}" var="s">
				<tr>
					<td>${s.firstName}</td>
					<td>${s.email}</td>
					<td>${s.password}</td>
					<td>${s.gender}</td>
					<td>${s.address}</td>
					<td>${s.hobby}</td>
					<td>${s.city}</td>
					<td>${s.pincode}</td>
					<td><a href="deleteStudent?studentId=${s.studentId}">DELETE</a> | <a href="viewStudent?studentId=${s.studentId}">VIEW</a> | <a href="editStudent?studentId=${s.studentId}">EDIT</a></td>
				</tr>
				
				
			</c:forEach>
		</tbody>
	</table>

</body>
</html>