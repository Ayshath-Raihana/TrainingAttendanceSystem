<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.mvc.model.MakeupRequest" %>

<%
if (session.getAttribute("studentId") == null ||
    !"student".equals(session.getAttribute("role"))) {

    response.sendRedirect(request.getContextPath() + "/login.jsp");
    return;
}

List<MakeupRequest> requests =
    (List<MakeupRequest>) request.getAttribute("requests");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Makeup Request History</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f1f3f8;
    margin: 0;
}

.container {
    width: 90%;
    margin: 50px auto;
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
    background-color: #2563eb;
    color: white;
}

.back {
    display: inline-block;
    margin-top: 20px;
    margin-right: 20px;
    color: #2563eb;
    text-decoration: none;
}
</style>
</head>

<body>

<div class="container">

    <h2>My Makeup Request History</h2>

    <% if (requests == null || requests.isEmpty()) { %>

        <p>No makeup requests found.</p>

    <% } else { %>

        <table>

            <tr>
                <th>Request ID</th>
                <th>Session ID</th>
                <th>Reason</th>
                <th>Preferred Date</th>
                <th>Status</th>
                <th>Trainer Note</th>
            </tr>

            <% for (MakeupRequest m : requests) { %>

            <tr>
                <td><%= m.getRequestId() %></td>
                <td><%= m.getSessionId() %></td>
                <td><%= m.getReason() %></td>
                <td><%= m.getPreferredDate() %></td>
                <td><%= m.getStatus() %></td>

                <td>
                    <%= m.getTrainerNote() == null
                        ? "Not available"
                        : m.getTrainerNote() %>
                </td>
            </tr>

            <% } %>

        </table>

    <% } %>

    <a class="back"
       href="<%= request.getContextPath() %>/AttendanceSummaryServlet">
        Back to Dashboard
    </a>

    <a class="back"
       href="<%= request.getContextPath() %>/LogoutServlet">
        Logout
    </a>

</div>

</body>
</html>
