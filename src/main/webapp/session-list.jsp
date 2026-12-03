
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.mvc.model.TrainingSession" %>

<%
    // Check student login
    if (session.getAttribute("studentId") == null ||
        !"student".equals(session.getAttribute("role"))) {

        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<TrainingSession> sessions =
        (List<TrainingSession>) request.getAttribute("sessions");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Session Schedule</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #f1f3f8;
    margin: 0;
    padding: 30px;
}

.container {
    width: 90%;
    margin: auto;
    background: white;
    padding: 25px;
    border-radius: 10px;
}

h2 {
    color: #2563eb;
    text-align: center;
}

table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 20px;
}

th, td {
    border: 1px solid #ddd;
    padding: 12px;
    text-align: center;
}

th {
    background: #2563eb;
    color: white;
}

.back {
    display: inline-block;
    margin-top: 20px;
    color: #2563eb;
    text-decoration: none;
}
</style>
</head>

<body>

<div class="container">

    <h2>Training Session Schedule</h2>

    <% if (sessions != null && !sessions.isEmpty()) { %>

        <table>
            <tr>
                <th>Session ID</th>
                <th>Topic</th>
                <th>Date</th>
                <th>Trainer</th>
            </tr>

            <% for (TrainingSession s : sessions) { %>

                <tr>
                    <td><%= s.getSessionId() %></td>
                    <td><%= s.getTopic() %></td>
                    <td><%= s.getSessionDate() %></td>
                    <td><%= s.getTrainerName() %></td>
                </tr>

            <% } %>
        </table>

    <% } else { %>

        <p>No training sessions available for your batch.</p>

    <% } %>

    <a class="back"
       href="<%= request.getContextPath() %>/AttendanceSummaryServlet">
        Back to Dashboard
    </a>

</div>

</body>
</html>
