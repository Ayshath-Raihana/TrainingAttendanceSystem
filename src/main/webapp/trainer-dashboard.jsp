
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    // Check trainer login
    if (session.getAttribute("trainerId") == null ||
        !"trainer".equals(session.getAttribute("role"))) {

        response.sendRedirect(
            request.getContextPath() + "/trainer-login.jsp");
        return;
    }

    String trainerName =
        (String) session.getAttribute("trainerName");

    if (trainerName == null) {
        trainerName = "Trainer";
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trainer Dashboard</title>

<style>

* {
    box-sizing: border-box;
}

body {
    font-family: Arial, sans-serif;
    background-color: #f1f3f8;
    margin: 0;
    padding: 0;
}

.header {
    background-color: #34495e;
    color: white;
    padding: 25px;
    text-align: center;
}

.header h1 {
    margin: 10px;
}

.header h2 {
    margin: 10px;
}

.container {
    width: 90%;
    max-width: 900px;
    margin: 40px auto;
    background-color: white;
    padding: 35px;
    border-radius: 10px;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
}

.welcome {
    text-align: center;
    color: #333;
    margin-bottom: 15px;
}

.description {
    text-align: center;
    color: #555;
    margin-bottom: 30px;
}

.menu {
    display: grid;
    grid-template-columns: repeat(2, 1fr);
    gap: 18px;
}

.menu a {
    display: block;
    background-color: #3498db;
    color: white;
    text-decoration: none;
    padding: 18px;
    text-align: center;
    border-radius: 6px;
    font-size: 16px;
    font-weight: bold;
}

.menu a:hover {
    background-color: #21618c;
}

.logout {
    background-color: #e74c3c !important;
}

.logout:hover {
    background-color: #c0392b !important;
}

@media (max-width: 600px) {

    .container {
        width: 95%;
        padding: 20px;
    }

    .menu {
        grid-template-columns: 1fr;
    }
}

</style>
</head>

<body>

    <div class="header">

        <h1>Training Session Attendance System</h1>

        <h2>Trainer Dashboard</h2>

    </div>

    <div class="container">

        <h2 class="welcome">
            Welcome, <%= trainerName %>!
        </h2>

        <p class="description">
            Manage student attendance and makeup requests.
        </p>

        <div class="menu">

            <!-- Mark Student Attendance -->
            <a href="<%= request.getContextPath() %>/TrainerAttendanceServlet">
                Mark Student Attendance
            </a>

            <!-- Manage Makeup Requests -->
            <a href="<%= request.getContextPath() %>/MakeupApprovalServlet">
                Manage Makeup Requests
            </a>

            <!-- Logout -->
            <a href="<%= request.getContextPath() %>/LogoutServlet"
               class="logout">
                Logout
            </a>

        </div>

    </div>

</body>
</html>
