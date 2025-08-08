<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="in.pentagon.studentApp.dto.Student" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Dashboard</title>
  <style>
    body {
  font-family: Arial, sans-serif;
  background-color: #f9f9f9;
  margin: 0;
  padding: 0;
}

header {
  background-color: #333;
  color: white;
  padding: 15px 25px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

header span {
  font-weight: bold;
  font-size: 16px;
}

header a {
  color: white;
  margin-left: 20px;
  text-decoration: none;
  font-size: 14px;
}

.nav-links {
  display: flex;
  gap: 20px;
}

h1 {
  text-align: center;
  margin-top: 30px;
}

.success {
  color: green;
  text-align: center;
  margin-top: 15px;
}

.search-box {
  text-align: center;
  margin-top: 20px;
}

.search-box input[type="text"] {
  width: 300px;
  padding: 8px;
  font-size: 14px;
  border: 1px solid #ccc;
  border-radius: 4px;
}

.search-box input[type="submit"] {
  padding: 8px 16px;
  margin-left: 10px;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

.search-box input[type="submit"]:hover {
  background-color: #45a049;
}

table {
  width: 100%;
  border-collapse: collapse;
  margin: 30px auto;
}

th, td {
  padding: 12px;
  border: 1px solid #ccc;
  text-align: center;
  font-size: 14px;
}

th {
  background-color: #eee;
}
.success
{
   color:green;
}
  </style>
</head>
<body>
    
  
  <%if(session.getAttribute("Student")!=null){%>
  <%Student s=(Student)(session.getAttribute("Student")); %>
  <header>
  <span>Welcome <%=s.getName() %></span>
  <div class="nav-links">
    <a href="viewUsers.jsp">View Users</a>
    <a href="forgotPass.jsp">Reset Password</a>
    <a href="updateUser.jsp">Update Data</a>
    <a href="logout" style="color: red;">Logout</a>
  </div>
</header>
  <%if(request.getAttribute("success")!=null){ %>
  <h3 class="success"><%=request.getAttribute("success") %></h3>
  <%} %>
  
  <h1>Dashboard</h1>

  

  <table>
    <thead>
      <tr>
        <th>User ID</th>
        <th>Name</th>
        <th>Phone</th>
        <th>Mail ID</th>
        <th>Branch</th>
        <th>Location</th>
      </tr>
    </thead>
    
    <tbody>
      <%-- Dummy static data or dynamic content can go here --%>
      <%-- You can remove this block once dynamic JDBC/Servlet code is added --%>
      <tr>
        <td><%=s.getId()%></td>
        <td><%=s.getName()%></td>
        <td><%=s.getPhone()%></td>
        <td><%=s.getMail()%></td>
        <td><%=s.getBranch()%></td>
        <td><%=s.getLoc()%></td>
      </tr>
      
    </tbody>
  </table>
  <div class="search-box">
    <form method="get" action="dashboard.jsp">
      <input type="text" name="search" placeholder="Enter the name of the student here">
      <input type="submit" value="Search">
    </form>
  </div>
  <%}
  else
  {
	  request.setAttribute("error","session expired!!...");
	  RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
	  rd.forward(request,response);
  }%>
   <table>
    <thead>
      <tr>
        <th>User ID</th>
        <th>Name</th>
        <th>Phone</th>
        <th>Mail ID</th>
        <th>Branch</th>
        <th>Location</th>
      </tr>
    </thead>
    
    <tbody>
      <%-- Dummy static data or dynamic content can go here --%>
      <%-- You can remove this block once dynamic JDBC/Servlet code is added --%>
      
      
    </tbody>
  </table>
</body>
</html>
