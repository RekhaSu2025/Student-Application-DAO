<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Reset Password</title>
  <style>
    * {
      box-sizing: border-box;
      margin: 0;
      padding: 0;
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }
    .fail{
    color:red;
     }
    body {
      background: linear-gradient(135deg, #f0f2f5, #dce3f0);
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      padding: 20px;
    }

    .container {
      background-color: #ffffff;
      padding: 35px 30px;
      border-radius: 12px;
      box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
      width: 100%;
      max-width: 400px;
    }

    h2 {
      text-align: center;
      color: #333;
      margin-bottom: 25px;
      font-size: 24px;
    }

    label {
      display: block;
      font-weight: 600;
      margin-bottom: 6px;
      color: #444;
    }

    input[type="text"],
    input[type="email"],
    input[type="password"] {
      width: 100%;
      padding: 10px 12px;
      border: 1px solid #ccc;
      border-radius: 6px;
      font-size: 15px;
      margin-bottom: 18px;
      transition: border-color 0.2s ease;
    }

    input[type="text"]:focus,
    input[type="email"]:focus,
    input[type="password"]:focus {
      outline: none;
      border-color: #007bff;
      box-shadow: 0 0 4px rgba(0, 123, 255, 0.3);
    }

    input[type="submit"],
    .btn {
      width: 100%;
      padding: 12px;
      background-color: #007bff;
      border: none;
      border-radius: 6px;
      color: #fff;
      font-size: 16px;
      font-weight: bold;
      cursor: pointer;
      transition: background-color 0.3s ease;
    }

    input[type="submit"]:hover,
    .btn:hover {
      background-color: #0056b3;
    }

    .info {
      margin-top: 15px;
      text-align: center;
      font-size: 14px;
      color: #666;
    }

    @media (max-width: 480px) {
      .container {
        padding: 25px 20px;
      }

      h2 {
        font-size: 20px;
      }

      input[type="submit"] {
        font-size: 15px;
      }
    }
  </style>
</head>
<body>
  <div class="container">
    <h2>Reset Password</h2>
   <%if(request.getAttribute("error")!=null){ %>
    <h3 class="fail"><%=request.getAttribute("error") %></h3>
    <%}%>
    
    <form action="ResetPassword" method="post">
      <label for="email">Email Address</label>
      <input type="email" name="email" placeholder="Enter your email" required />

      <label for="phone">Phone Number</label>
      <input type="text" name="phone" placeholder="Enter your phone number" required />

      <label for="newpass">New Password</label>
      <input type="password" name="newpass" placeholder="Enter new password" required />

      <label for="confirmpass">Confirm Password</label>
      <input type="password" name="confirmpass" placeholder="Confirm new password" required />

      <input type="submit" value="Reset Password" class="btn" />
    </form>
    
  </div>
</body>
</html>
