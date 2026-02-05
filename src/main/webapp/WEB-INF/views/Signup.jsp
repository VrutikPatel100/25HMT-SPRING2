<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<h2>SIGNUP</h2>
<form action="saveuser" method="post">
    <label>First Name:</label>
    <input type="text" name="firstName"/><br/><br/>

    <label>Last Name:</label>
    <input type="text" name="lastName"/><br/><br/>


	<label>Email :</label>
    <input type="text" name="email"/><br/><br/>
    
    <label>Password:</label>
    <input type="text" name="password"/><br/><br/>
    
    <input type="submit" value="signup"/>
</form>
</body>
</html>