<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Form</title>
</head>
<body>

<h2>Student Form</h2>

<form action="Studentinfo" method="post">

    First Name:
    <input type="text" name="firstName">${result.getFieldError("firstName").defaultMessage}<br><br>

    Email:
    <input type="email" name="email">${result.getFieldError("email").defaultMessage}<br><br>

    Password:
    <input type="password" name="password">${result.getFieldError("password").defaultMessage}<br><br>

    Gender:
    <input type="radio" name="gender" value="Male"> Male
    <input type="radio" name="gender" value="Female">Female   ${result.getFieldError("gender").defaultMessage} <br><br>

    Address:
    <textarea name="address"></textarea>${result.getFieldError("address").defaultMessage}<br><br>

    Hobby:
    <input type="checkbox" name="hobby" value="Reading"> Reading
    <input type="checkbox" name="hobby" value="Sports"> Sports
    <input type="checkbox" name="hobby" value="Music"> Music
    ${result.getFieldError("hobby").defaultMessage}
    <br><br>

    City:
    <select name="city">    
        <option value="">Select City</option>
        <option value="himmatnagar">HIMMATNAGAR</option>
        <option value="ahmedabad">AHMEDABAD</option>
        <option value="gandhinagar">GANDHINAGAR</option>
            
    </select>${result.getFieldError("city").defaultMessage}<br><br>

    Pincode:
    <input type="text" name="pincode">${result.getFieldError("pincode").defaultMessage}<br><br>

    <input type="submit" value="Submit">

</form>

</body>
</html>
