<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="in.pentagon.studentApp.dto.Student" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Update Account</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background-color: gray;
      margin: 0;
      padding: 0;
    }
    form {
      margin-top: 50px;
    }
    .div1 {
      background-color: pink;
      display: flex;
      justify-content: center;
      padding: 20px;
      border-radius: 12px;
      width: fit-content;
      margin: 0 auto;
      box-shadow: 0 0 15px rgba(0,0,0,0.2);
    }
    table {
      background-color: white;
      padding: 20px;
      border-radius: 10px;
      border-collapse: separate;
      border-spacing: 0 15px;
    }
    td {
      padding: 10px;
    }
    .btn {
      padding: 8px 16px;
      border: none;
      background-color: #007BFF;
      color: white;
      cursor: pointer;
      border-radius: 4px;
    }
    .btn:hover {
      background-color: #0056b3;
    }
    .success {
      color: green;
      text-align: center;
    }
    .table-heading {
      text-align: center;
      font-size: 18px;
      font-weight: bold;
      padding-bottom: 10px;
      color: #333;
    }
    .fail{ 
    color:red;
    }
  </style>
</head>
<body>
<% if(session.getAttribute("Student")!=null){ %>
<% Student s=(Student)session.getAttribute("Student") ;%>
  <form action="update" method="post">
    
    <center>
      <h2><b>Pentagon Space</b></h2>
     <%if(request.getAttribute("error")!=null){ %>
  <h3 class="fail"><%=request.getAttribute("error") %></h3>
  <%} %> 
    </center>

    <div class="div1">
      <table>
        <tr>
          <td colspan="2" class="table-heading">Update Your Account</td>
        </tr>
        <tr>
          <td>Enter your Name:</td>
          <td><input type="text" name="user" value=<%=s.getName() %> ></td>
        </tr>
        <tr>
          <td>Enter your Phone Number:</td>
          <td><input type="tel" name="phone" value=<%=s.getPhone() %> ></td>
        </tr>
        <tr>
          <td>Enter your Mail:</td>
          <td><input type="email" name="mail" value=<%=s.getMail() %>></td>
        </tr>
        <tr>
          <td>Enter your Branch:</td>
          <td><input type="text" name="branch" value=<%=s.getBranch() %> ></td>
        </tr>
        <tr>
          <td>Enter your Location:</td>
          <td><input type="text" name="loc" value=<%=s.getLoc() %> ></td>
        </tr>
        <tr>
          <td><input type="submit" value="Update" class="btn"></td>
          <td><input type="submit" value="Back" class="btn" ><a href="Dashboard.jsp">Back</a></td>
          <!--<td><input type="button" value="Back" class="btn" onclick="history.back()"></td>  -->
        </tr>
      </table>
    </div>
  </form>
  <%}
  else
  {
	  request.setAttribute("error","session expired!!...");
	  RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
	  rd.forward(request,response);
  }%>
</body>
</html>
