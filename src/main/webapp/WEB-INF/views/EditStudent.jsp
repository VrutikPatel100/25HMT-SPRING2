<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="updateStudent" method="post">

    <input type="hidden" name="studentId" value="${student.studentId}"/>

    FirstName :
    <input type="text" name="firstName" value="${student.firstName}"/>
    <br><br>

    Email :
    <input type="text" name="email" value="${student.email}"/>
    <br><br>

    Password :
    <input type="text" name=password value="${student.password}"/>
    <br><br>

    Gender :
    <input type="text" name="totalHours" value="${student.gender}"/>
    <br><br>
       
    Address :
    <input type="text" name="address" value="${student.address}"/>
    <br><br>
    
    Hobby :
    <input type="text" name="hobby" value="${student.hobby}"/>
    <br><br>
    
    City :
    <input type="text" name="city" value="${student.city}"/>
    <br><br>
    
    Pincode :
    <input type="text" name="pincode" value="${student.pincode}"/>
    <br><br>

    <input type="submit" value="Update Student"/>
</form>

	
	
</body>
</html>