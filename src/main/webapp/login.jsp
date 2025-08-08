<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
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
}

.login-container {
    background: #fff;
    padding: 30px 40px;
    border-radius: 12px;
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
    width: 450px;
    text-align: center;
}


.login-container h2 {
    color: #1976d2;
    font-size: 20px;
    margin-bottom: 20px;
}

form {
    display: flex;
    flex-direction: column;
    gap: 15px;
    text-align: left;
}

label {
    font-weight: bold;
    color: #333;
}

form input {
    width: 100%;
    padding: 10px;
    border: 1px solid #ccc;
    border-radius: 6px;
    font-size: 14px;
}

.btn {
    background: #1976d2;
    color: #fff;
    padding: 10px;
    border: none;
    font-size: 16px;
    font-weight: bold;
    border-radius: 6px;
    cursor: pointer;
    width: 100px;
}

.btn:hover {
    background: #1565c0;
}

.options {
    display: flex;
    justify-content: space-between;
    font-size: 14px;
    margin-top: 8px;
}

.options a {
    color: #1976d2;
    text-decoration: none;
    font-weight: bold;
}

.signup-text {
    margin-top: 15px;
    font-size: 14px;
    text-align: center;
}

.signup-text a {
    color: #1976d2;
    text-decoration: none;
    font-weight: bold;
}
.success
{
   color:green;
}
.fail
{ color: red;
}
</style>
</head>
<body>
<div class="login-container">
   
    <h2>Login</h2>
    <form action="login" method="post">
    <%if(request.getAttribute("success")!=null){ %>
    <h3 class="success"><%=request.getAttribute("success") %></h3>
    <%}%>
 
    <%if(request.getAttribute("error")!=null){ %>
    <h3 class="fail"><%=request.getAttribute("error") %></h3>
    <%}%>
        <label>Enter your Mail ID:</label>
        <input type="text" name="mail" required>

        <label>Enter the Password:</label>
        <input type="password" name="password" required>

        <div>
            <input type="submit" value="Login" class="btn">
            <a href="forgotPass.jsp">Forgot password?</a>
        </div>

        <p class="signup-text">Don't have an account? <a href="signup.jsp">Signup</a></p>
    </form>
</div>
</body>
</html>