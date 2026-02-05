<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<form action="updateBatch" method="post">

    <input type="hidden" name="batchId" value="${batch.batchId}"/>

    BatchName :
    <input type="text" name="batchName" value="${batch.batchName}"/>
    <br><br>

    Subject :
    <input type="text" name="subjectName" value="${batch.subjectName}"/>
    <br><br>

    FacultyName :
    <input type="text" name="facultyName" value="${batch.facultyName}"/>
    <br><br>

    TotalHours :
    <input type="text" name="totalHours" value="${batch.totalHours}"/>
    <br><br>

    <input type="submit" value="Update Batch"/>
</form>

	
	
</body>
</html>