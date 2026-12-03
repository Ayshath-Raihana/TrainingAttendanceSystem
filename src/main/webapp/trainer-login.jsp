
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trainer Login</title>

<style>

body {
    font-family: Arial, sans-serif;
    background-color: #f1f3f8;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
    margin: 0;
}

.container {
    background: white;
    padding: 35px;
    width: 350px;
    border-radius: 10px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

h2 {
    text-align: center;
    color: #2563eb;
    margin-bottom: 25px;
}

label {
    display: block;
    margin-bottom: 8px;
}

input {
    width: 100%;
    padding: 12px;
    margin-bottom: 20px;
    box-sizing: border-box;
}

button {
    width: 100%;
    padding: 12px;
    background-color: #2563eb;
    color: white;
    border: none;
    cursor: pointer;
    border-radius: 5px;
}

button:hover {
    background-color: #1d4ed8;
}

.error {
    color: red;
    text-align: center;
    margin-bottom: 15px;
}

.back-link {
    text-align: center;
    margin-top: 20px;
}

.back-link a {
    color: #2563eb;
    text-decoration: none;
}

</style>
</head>

<body>

<div class="container">

    <h2>Trainer Login</h2>

    <% if(request.getAttribute("error") != null) { %>

        <p class="error">
            <%= request.getAttribute("error") %>
        </p>

    <% } %>

    <form action="<%= request.getContextPath() %>/TrainerLoginServlet"
          method="post">

        <label>Email:</label>

        <input type="email"
               name="email"
               placeholder="Enter email"
               autocomplete="username"
               required>

        <label>Password:</label>

        <input type="password"
               name="password"
               placeholder="Enter password"
               autocomplete="current-password"
               required>

        <button type="submit">Login</button>

    </form>

    <div class="back-link">
        <a href="<%= request.getContextPath() %>/login.jsp">
            Back to Student Login
        </a>
    </div>

</div>

</body>
</html>
