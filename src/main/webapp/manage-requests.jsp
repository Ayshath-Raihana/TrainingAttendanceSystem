
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.mvc.model.MakeupRequest" %>

<%
    // Check trainer login
    if (session.getAttribute("trainerId") == null ||
        !"trainer".equals(session.getAttribute("role"))) {

        response.sendRedirect(request.getContextPath() + "/trainer-login.jsp");
        return;
    }

    List<MakeupRequest> requests =
        (List<MakeupRequest>) request.getAttribute("requests");

    String message = (String) session.getAttribute("message");
    String error = (String) session.getAttribute("error");

    session.removeAttribute("message");
    session.removeAttribute("error");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Makeup Requests</title>

<style>
body {
    font-family: Arial, sans-serif;
    background: #f1f3f8;
    margin: 0;
    padding: 30px;
}

.container {
    width: 95%;
    margin: auto;
    background: white;
    padding: 25px;
    border-radius: 10px;
}

h2 {
    text-align: center;
    color: #2563eb;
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

input, select {
    padding: 8px;
    margin: 5px;
}

button {
    padding: 9px 15px;
    border: none;
    color: white;
    border-radius: 4px;
    cursor: pointer;
}

.approve {
    background: #198754;
}

.reject {
    background: #dc3545;
}

.success {
    color: green;
    text-align: center;
}

.error {
    color: red;
    text-align: center;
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

    <h2>Manage Makeup Requests</h2>

    <% if (message != null) { %>
        <p class="success"><%= message %></p>
    <% } %>

    <% if (error != null) { %>
        <p class="error"><%= error %></p>
    <% } %>

    <% if (requests != null && !requests.isEmpty()) { %>

        <table>

            <tr>
                <th>Request ID</th>
                <th>Student ID</th>
                <th>Session ID</th>
                <th>Reason</th>
                <th>Preferred Date</th>
                <th>Review Request</th>
            </tr>

            <% for (MakeupRequest r : requests) { %>

                <tr>
                    <td><%= r.getRequestId() %></td>

                    <td><%= r.getStudentId() %></td>

                    <td><%= r.getSessionId() %></td>

                    <td><%= r.getReason() %></td>

                    <td><%= r.getPreferredDate() %></td>

                    <td>
                        <form action="<%= request.getContextPath() %>/UpdateMakeupRequestServlet"
                              method="post">

                            <input type="hidden"
                                   name="requestId"
                                   value="<%= r.getRequestId() %>">

                            <select name="status" required>
                                <option value="">Select Status</option>
                                <option value="Approved">Approve</option>
                                <option value="Rejected">Reject</option>
                            </select>

                            <input type="text"
                                   name="trainerNote"
                                   placeholder="Enter response note"
                                   maxlength="1000"
                                   required>

                            <button type="submit" class="approve">
                                Submit
                            </button>

                        </form>
                    </td>
                </tr>

            <% } %>

        </table>

    <% } else { %>

        <p style="text-align:center;">
            No pending makeup requests available.
        </p>

    <% } %>

    <a class="back"
       href="<%= request.getContextPath() %>/trainer-dashboard.jsp">
        Back to Trainer Dashboard
    </a>

</div>

</body>
</html>
