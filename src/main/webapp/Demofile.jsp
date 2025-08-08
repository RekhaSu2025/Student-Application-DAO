<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.Random "%>
    <%@ page import="java.util.Date" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>To print date </title>
<style type="text/css">
  body{
     background-image: url("/images/JSPIMAGE.jpg");
     background-size: cover;
    
  }
  h1{
    color: red;
  }
</style>
</head>
<body>
      <%Random r=new Random(); %>
      <h1><%=r.nextLong()%></h1>
     <%Date d=new Date(); %>
      <h1><%=d %></h1>
</body>
</html>
