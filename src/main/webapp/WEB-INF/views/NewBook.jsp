<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<form action="bookuser" method="post"> 

	BOOK NAME :- <input type="text" name="bookName">${result.getFieldError("bookName").defaultMessage}<br><br> 
	
	AUTHOR :- <input type="text" name="author">${result.getFieldError("author").defaultMessage}<br><br>
	 
	 PRICE :-<input type="text" name="price">${result.getFieldError("price").defaultMessage}<br><br>
	 
	 RATING :-<input type="text" name="rating">${result.getFieldError("rating").defaultMessage}<br><br>
	 
	 
	 <input type="submit" value="add book">
</form>
</body>
</html>