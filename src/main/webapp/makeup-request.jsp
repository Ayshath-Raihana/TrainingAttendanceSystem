
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.List,com.mvc.model.TrainingSession" %>

<%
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
<title>Makeup Session Request</title>

<style>
body {
    font-family: Arial, sans-serif;
    background-color: #f1f3f8;
    margin: 0;
    padding: 40px;
}

.container {
    width: 90%;
    max-width: 450px;
    margin: 40px auto;
    padding: 30px;
    background-color: white;
    border-radius: 12px;
    box-shadow: 0 3px 12px rgba(0,0,0,0.1);
}

h2 {
    text-align: center;
    color: #2563eb;
    margin-bottom: 25px;
}

label {
    display: block;
    margin-top: 15px;
    margin-bottom: 8px;
}

input, textarea, select {
    width: 100%;
    padding: 12px;
    box-sizing: border-box;
    border: 1px solid #ccc;
    border-radius: 5px;
    font-size: 15px;
}

textarea {
    height: 90px;
    resize: vertical;
}

button {
    width: 100%;
    padding: 12px;
    margin-top: 20px;
    background-color: #2563eb;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    font-size: 16px;
}

.success {
    color: green;
    text-align: center;
    font-weight: bold;
}

.error {
    color: red;
    text-align: center;
    font-weight: bold;
}

.back {
    display: block;
    text-align: center;
    margin-top: 20px;
}
</style>
</head>

<body>

<div class="container">

    <h2>Makeup Session Request</h2>

    <% if (request.getAttribute("message") != null) { %>
        <p class="success">
            <%= request.getAttribute("message") %>
        </p>
    <% } %>

    <% if (request.getAttribute("error") != null) { %>
        <p class="error">
            <%= request.getAttribute("error") %>
        </p>
    <% } %>

    <% if (sessions != null && !sessions.isEmpty()) { %>

    <form action="<%= request.getContextPath() %>/MakeupRequestServlet"
          method="post">

        <label>Select Absent Session:</label>

        <select name="sessionId" required>
            <option value="">-- Select Session --</option>

            <% for (TrainingSession s : sessions) { %>

                <option value="<%= s.getSessionId() %>">
                    Session <%= s.getSessionId() %> -
                    <%= s.getTopic() %> -
                    <%= s.getSessionDate() %>
                </option>

            <% } %>

        </select>

        <label>Reason:</label>

        <textarea name="reason"
                  placeholder="Enter your reason"
                  maxlength="1000"
                  required></textarea>

        <label>Preferred Makeup Date:</label>

        <input type="date"
               name="preferredDate"
               required>

        <button type="submit">
            Submit Request
        </button>

    </form>

    <% } else { %>

        <p class="error">
            No eligible absent sessions available for makeup request.
        </p>

    <% } %>

    <a class="back"
       href="<%= request.getContextPath() %>/AttendanceSummaryServlet">
        Back to Dashboard
    </a>

</div>

</body>
</html>
