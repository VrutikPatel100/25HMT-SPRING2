<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>INPUT CALC</h2>

	<form action="CalcUser" method="post">
		NO 1:- <input type="text" name="no1"><br><br>
		NO 2:- <input type="text" name="no2"><br><br>
		
	ADDITION:-	<input type="radio" name="choice" value="add"><br><br>
	SUBTRACTION:-	<input type="radio" name="choice" value="sub"><br><br>
	MULTIPLICATION:-	<input type="radio" name="choice" value="mul"><br><br>
	DIVITION:-	<input type="radio" name="choice" value="div"><br><br>
		
		<input type="submit" value="submit">
	</form>
	
	
	
</body>
</html>