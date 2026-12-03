
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Login</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f2f4f8;
    margin: 0;
    padding: 0;
}

.container {
    width: 350px;
    margin: 100px auto;
    background: white;
    padding: 30px;
    border-radius: 10px;
    box-shadow: 0 0 10px #ccc;
}

h2 {
    text-align: center;
    color: #333;
}

input {
    width: 100%;
    padding: 12px;
    margin: 10px 0;
    box-sizing: border-box;
    border: 1px solid #ccc;
    border-radius: 5px;
}

button {
    width: 100%;
    padding: 12px;
    background-color: #2563eb;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

button:hover {
    background-color: #1d4ed8;
}

.error {
    color: red;
    text-align: center;
}

.trainer-link {
    text-align: center;
    margin-top: 20px;
}

.trainer-link a {
    color: #2563eb;
    text-decoration: none;
    font-weight: bold;
}

.trainer-link a:hover {
    text-decoration: underline;
}
</style>

</head>

<body>

<div class="container">

    <h2>Student Login</h2>

    <p class="error">${error}</p>

    <!-- Student Login Form -->
    <form action="<%= request.getContextPath() %>/LoginServlet"
          method="post">

        <input type="email"
               name="email"
               placeholder="Enter Email"
               required>

        <input type="password"
               name="password"
               placeholder="Enter Password"
               required>

        <button type="submit">Login</button>

    </form>

    <hr>

    <!-- Trainer Login Link -->
    <p class="trainer-link">
        Trainer?
        <a href="<%= request.getContextPath() %>/trainer-login.jsp">
            Trainer Login
        </a>
    </p>

</div>

</body>
</html>
