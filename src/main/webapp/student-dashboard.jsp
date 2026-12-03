
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
if (session.getAttribute("studentId") == null ||
    !"student".equals(session.getAttribute("role"))) {

    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f2f4f8;
    margin: 0;
}

.header {
    background-color: #2563eb;
    color: white;
    padding: 20px;
    text-align: center;
}

.container {
    width: 80%;
    margin: 40px auto;
    background: white;
    padding: 30px;
    border-radius: 10px;
}

h2 {
    color: #2563eb;
}

table {
    border-collapse: collapse;
    margin-top: 20px;
}

th, td {
    border: 1px solid #ddd;
    padding: 12px;
}

th {
    background-color: #2563eb;
    color: white;
}

.links a {
    display: inline-block;
    margin: 10px 10px 10px 0;
    padding: 10px 15px;
    background-color: #2563eb;
    color: white;
    text-decoration: none;
    border-radius: 5px;
}
</style>
</head>

<body>

<div class="header">
    <h1>Training Session Attendance System</h1>
</div>

<div class="container">

    <h2>Welcome, ${sessionScope.studentName}!</h2>

    <h3>Student Dashboard</h3>

    <h2>Attendance Summary</h2>

    <table>
        <tr>
            <th>Total Sessions</th>
            <td>${summary.totalSessions}</td>
        </tr>

        <tr>
            <th>Present Count</th>
            <td>${summary.presentCount}</td>
        </tr>

        <tr>
            <th>Absent Count</th>
            <td>${summary.absentCount}</td>
        </tr>

        <tr>
            <th>Attendance Percentage</th>
            <td>${summary.attendancePercentage}%</td>
        </tr>
    </table>

    <p>Your Student ID: ${sessionScope.studentId}</p>

    <p>Welcome to your training attendance portal.</p>

    <div class="links">

        <a href="<%= request.getContextPath() %>/SessionServlet">
            View Training Sessions
        </a>

        <a href="<%= request.getContextPath() %>/MakeupRequestServlet">
            Request Makeup Session
        </a>

        <a href="<%= request.getContextPath() %>/MakeupHistoryServlet">
            View Makeup Request History
        </a>

        <a href="<%= request.getContextPath() %>/LogoutServlet">
            Logout
        </a>

    </div>

</div>

</body>
</html>
