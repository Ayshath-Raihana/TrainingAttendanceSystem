
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.mvc.model.Attendance" %>
<%@ page import="com.mvc.model.TrainingSession" %>

<%
    // Check trainer login
    if (session.getAttribute("trainerId") == null ||
        !"trainer".equals(session.getAttribute("role"))) {

        response.sendRedirect(
            request.getContextPath() + "/trainer-login.jsp");
        return;
    }

    List<TrainingSession> sessions =
        (List<TrainingSession>) request.getAttribute("sessions");

    List<Attendance> students =
        (List<Attendance>) request.getAttribute("students");

    Object selectedId =
        request.getAttribute("selectedSessionId");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Mark Attendance</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f1f3f8;
    margin: 0;
}

.header {
    background-color: #2563eb;
    color: white;
    text-align: center;
    padding: 20px;
}

.container {
    width: 90%;
    margin: 40px auto;
    background: white;
    padding: 25px;
    border-radius: 10px;
}

h2 {
    color: #2563eb;
}

select {
    padding: 10px;
    width: 300px;
    margin: 10px 0;
}

button {
    padding: 10px 20px;
    background-color: #2563eb;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

button:hover {
    background-color: #1d4ed8;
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

.success {
    color: green;
}

.error {
    color: red;
}

.back {
    display: inline-block;
    margin-top: 20px;
    color: #2563eb;
    text-decoration: none;
}

.back:hover {
    text-decoration: underline;
}
</style>
</head>

<body>

<div class="header">
    <h1>Training Attendance System</h1>
    <h3>Mark Student Attendance</h3>
</div>

<div class="container">

    <h2>Select Training Session</h2>

    <form action="<%= request.getContextPath() %>/TrainerAttendanceServlet"
          method="get">

        <select name="sessionId" required>

            <option value="">Select Session</option>

            <% if (sessions != null) {
                for (TrainingSession s : sessions) { %>

                <option value="<%= s.getSessionId() %>"
                    <%= selectedId != null &&
                        ((Integer) selectedId).intValue()
                        == s.getSessionId()
                        ? "selected" : "" %>>

                    <%= s.getTopic() %> -
                    <%= s.getSessionDate() %>

                </option>

            <% } } %>

        </select>

        <button type="submit">View Students</button>

    </form>

    <% if ("1".equals(request.getParameter("saved"))) { %>

        <p class="success">
            Attendance saved successfully!
        </p>

    <% } %>

    <% if ("1".equals(request.getParameter("error"))) { %>

        <p class="error">
            Some attendance records could not be saved.
            Please check the selections and try again.
        </p>

    <% } %>

    <% if (students != null) { %>

        <h2>Student Attendance</h2>

        <% if (students.isEmpty()) { %>

            <p>No students found for this session.</p>

        <% } else { %>

        <form action="<%= request.getContextPath() %>/TrainerAttendanceServlet"
              method="post">

            <input type="hidden"
                   name="sessionId"
                   value="<%= selectedId %>">

            <table>

                <tr>
                    <th>Student ID</th>
                    <th>Student Name</th>
                    <th>Present</th>
                    <th>Absent</th>
                </tr>

                <% for (Attendance a : students) { %>

                <tr>

                    <td>
                        <%= a.getStudentId() %>

                        <input type="hidden"
                               name="studentIds"
                               value="<%= a.getStudentId() %>">
                    </td>

                    <td><%= a.getStudentName() %></td>

                    <td>
                        <input type="radio"
                               name="status_<%= a.getStudentId() %>"
                               value="Present"
                               <%= "Present".equals(
                                   a.getAttendanceStatus())
                                   ? "checked" : "" %>
                               required>
                    </td>

                    <td>
                        <input type="radio"
                               name="status_<%= a.getStudentId() %>"
                               value="Absent"
                               <%= "Absent".equals(
                                   a.getAttendanceStatus())
                                   ? "checked" : "" %>
                               required>
                    </td>

                </tr>

                <% } %>

            </table>

            <br>

            <button type="submit">Save Attendance</button>

        </form>

        <% } %>

    <% } %>

    <!-- Corrected dashboard link -->
    <a class="back"
       href="<%= request.getContextPath() %>/trainer-dashboard.jsp">
        Back to Trainer Dashboard
    </a>

</div>

</body>
</html>
