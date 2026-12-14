<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
<%@ page import="com.cdac.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registered Student List </title>
</head>
<body>
<center>
<h1>Register Students</h1>
<hr />
<hr />
<table border=:"1" cellpadding="10">
<tr>
<th> Student ID </th>
<th> Student Name </th>
<th> Course Alloted </th>
<th> Marks Obtained </th>
</tr>

<%

List<Student> list = (List<Student>) request.getAttribute("students");

if(list != null)
{
	for(Student s: list)
	{
%>

<tr>
<td> <%= s.getId() %></td>
<td> <%=s.getName() %></td>
<td> <%= s.getCourse() %> </td>
<td> <%= s.getMarks() %> </td>
</tr>

<%
	}
}
%>
</table>
</center>

<br/>
<br/>

<a href="Register.html" > Back to registration ?</a>


</body>
</html>