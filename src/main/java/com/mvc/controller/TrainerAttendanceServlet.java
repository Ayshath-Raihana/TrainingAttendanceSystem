
package com.mvc.controller;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.AttendanceDAO;
import com.mvc.dao.SessionDAO;
import com.mvc.model.Attendance;
import com.mvc.model.TrainingSession;

@WebServlet("/TrainerAttendanceServlet")
public class TrainerAttendanceServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // DISPLAY TRAINING SESSIONS AND STUDENTS
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check trainer login
        if (session == null ||
            session.getAttribute("trainerId") == null ||
            !"trainer".equals(session.getAttribute("role"))) {

            response.sendRedirect(
                    request.getContextPath() + "/trainer-login.jsp");
            return;
        }

        SessionDAO sessionDAO = new SessionDAO();

        // Get all training sessions
        List<TrainingSession> sessions =
                sessionDAO.viewAllSessions();

        request.setAttribute("sessions", sessions);

        String sessionId = request.getParameter("sessionId");

        if (sessionId != null && !sessionId.trim().isEmpty()) {

            try {

                int id = Integer.parseInt(sessionId.trim());

                if (id <= 0) {
                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }

                // Get students for selected session
                AttendanceDAO attendanceDAO =
                        new AttendanceDAO();

                List<Attendance> students =
                        attendanceDAO.getStudentsForAttendance(id);

                request.setAttribute("students", students);

                request.setAttribute("selectedSessionId", id);

            } catch (NumberFormatException e) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST);
                return;
            }
        }

        // Open trainer attendance page
        request.getRequestDispatcher("/trainer-attendance.jsp")
               .forward(request, response);
    }

    // SAVE STUDENT ATTENDANCE
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check trainer login
        if (session == null ||
            session.getAttribute("trainerId") == null ||
            !"trainer".equals(session.getAttribute("role"))) {

            response.sendRedirect(
                    request.getContextPath() + "/trainer-login.jsp");
            return;
        }

        try {

            String sessionValue =
                    request.getParameter("sessionId");

            if (sessionValue == null ||
                sessionValue.trim().isEmpty()) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            int sessionId =
                    Integer.parseInt(sessionValue.trim());

            if (sessionId <= 0) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            // Check whether session exists
            SessionDAO sessionDAO = new SessionDAO();

            List<TrainingSession> sessions =
                    sessionDAO.viewAllSessions();

            boolean validSession = false;

            for (TrainingSession s : sessions) {

                if (s.getSessionId() == sessionId) {
                    validSession = true;
                    break;
                }
            }

            if (!validSession) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            // Get actual students belonging to this session
            AttendanceDAO dao = new AttendanceDAO();

            List<Attendance> students =
                    dao.getStudentsForAttendance(sessionId);

            String[] submittedIds =
                    request.getParameterValues("studentIds");

            if (submittedIds == null ||
                students.isEmpty() ||
                submittedIds.length != students.size()) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/TrainerAttendanceServlet?sessionId="
                        + sessionId + "&error=1");
                return;
            }

            // Create a set of valid student IDs
            Set<Integer> validStudentIds = new HashSet<Integer>();

            for (Attendance a : students) {
                validStudentIds.add(a.getStudentId());
            }

            // Check submitted student IDs
            Set<Integer> submittedStudentIds =
                    new HashSet<Integer>();

            for (String value : submittedIds) {

                int studentId = Integer.parseInt(value);

                if (!validStudentIds.contains(studentId) ||
                    !submittedStudentIds.add(studentId)) {

                    response.sendError(
                            HttpServletResponse.SC_BAD_REQUEST);
                    return;
                }
            }

            boolean allSaved = true;

            // Save attendance
            for (Attendance a : students) {

                int studentId = a.getStudentId();

                String status = request.getParameter(
                        "status_" + studentId);

                if (!"Present".equals(status) &&
                    !"Absent".equals(status)) {

                    allSaved = false;
                    break;
                }

                boolean result = dao.markAttendance(
                        sessionId,
                        studentId,
                        status);

                if (!result) {
                    allSaved = false;
                    break;
                }
            }

            if (allSaved) {

                response.sendRedirect(
                        request.getContextPath()
                        + "/TrainerAttendanceServlet?sessionId="
                        + sessionId + "&saved=1");

            } else {

                response.sendRedirect(
                        request.getContextPath()
                        + "/TrainerAttendanceServlet?sessionId="
                        + sessionId + "&error=1");
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
