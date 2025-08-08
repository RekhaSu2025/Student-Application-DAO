<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Application Form</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<style>
  * {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: Arial, sans-serif;
  }

  body {
    background: linear-gradient(135deg, #dbeafe, #bfdbfe);
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    padding: 10px;
  }

  .form-container {
    background: #fff;
    padding: 20px 25px;
    border-radius: 10px;
    box-shadow: 0 3px 15px rgba(0, 0, 0, 0.1);
    width: 100%;
    max-width: 400px;
  }

  .form-container h2 {
    text-align: center;
    color: #1976d2;
    font-size: 20px;
    margin-bottom: 18px;
  }

  form {
    display: flex;
    flex-direction: column;
    gap: 14px;
  }

  .form-row {
    display: flex;
    flex-direction: column;
  }

  label {
    font-weight: bold;
    color: #333;
    margin-bottom: 5px;
  }

  input[type="text"],
  input[type="email"],
  input[type="tel"],
  input[type="password"],
  select {
    padding: 8px;
    font-size: 14px;
    border: 1px solid #ccc;
    border-radius: 5px;
  }

  input:focus,
  select:focus {
    border-color: #1976d2;
    outline: none;
    box-shadow: 0 0 4px rgba(25, 118, 210, 0.3);
  }

  .btn {
    background: #1976d2;
    color: white;
    padding: 10px;
    border: none;
    font-size: 15px;
    font-weight: bold;
    border-radius: 5px;
    cursor: pointer;
    margin-top: 10px;
    transition: background 0.3s;
  }

  .btn:hover {
    background: #1565c0;
  }

  .login-text {
    text-align: center;
    margin-top: 12px;
    font-size: 13px;
  }

  .login-text a {
    color: #1976d2;
    text-decoration: none;
    font-weight: bold;
  }

  .login-text a:hover {
    text-decoration: underline;
  }
  .fail{
            color:red;
  }
</style>
</head>
<body>
<div class="form-container">
  <h2>Application Form</h2>
  <form action="signup" method="post">
  
   <%if(request.getAttribute("error")!=null){ %>
    <h3 class="fail"><%=request.getAttribute("error") %></h3>
    <%}%>
    
    <div class="form-row">
      <label>Enter your Name:</label>
      <input type="text" name="name" required />
    </div>

    <div class="form-row">
      <label>Enter the Phone number:</label>
      <input type="tel" name="number" required />
    </div>

    <div class="form-row">
      <label>Enter the Mail ID:</label>
      <input type="email" name="email" required />
    </div>

    <div class="form-row">
      <label>Enter the Branch:</label>
      <select name="branch" required>
        <option value="">--Select Branch--</option>
        <option value="ISE">ISE</option>
        <option value="CSE">CSE</option>
        <option value="ECE">ECE</option>
      </select>
    </div>

    <div class="form-row">
      <label>Enter the Location:</label>
      <input type="text" name="loc" required />
    </div>

    <div class="form-row">
      <label>Enter the Password:</label>
      <input type="password" name="password" required />
    </div>

    <div class="form-row">
      <label>Confirm the Password:</label>
      <input type="password" name="confirm_password" required />
    </div>

    <input type="submit" value="signup" class="btn" />

    <p class="login-text">Already have an account? <a href="login.jsp">Login</a></p>
  </form>
</div>
</body>
</html>

     