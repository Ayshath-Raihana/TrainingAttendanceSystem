
package com.mvc.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.MakeupRequestDAO;
import com.mvc.dao.SessionDAO;
import com.mvc.model.TrainingSession;

@WebServlet("/MakeupRequestServlet")
public class MakeupRequestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // LOAD ABSENT SESSIONS
    private void loadAbsentSessions(HttpServletRequest request,
                                    int studentId) {

        SessionDAO dao = new SessionDAO();

        List<TrainingSession> sessions =
                dao.viewAbsentSessions(studentId);

        request.setAttribute("sessions", sessions);
    }

    // DISPLAY MAKEUP REQUEST FORM
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("studentId") == null ||
            !"student".equals(session.getAttribute("role"))) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        int studentId =
                (Integer) session.getAttribute("studentId");

        // Load only absent sessions for this student
        loadAbsentSessions(request, studentId);

        request.getRequestDispatcher("/makeup-request.jsp")
               .forward(request, response);
    }

    // SUBMIT MAKEUP REQUEST
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("studentId") == null ||
            !"student".equals(session.getAttribute("role"))) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        int studentId =
                (Integer) session.getAttribute("studentId");

        String sessionId = request.getParameter("sessionId");
        String reason = request.getParameter("reason");
        String preferredDate =
                request.getParameter("preferredDate");

        if (sessionId == null || reason == null ||
            preferredDate == null ||
            sessionId.trim().isEmpty() ||
            reason.trim().isEmpty() ||
            preferredDate.trim().isEmpty()) {

            request.setAttribute("error",
                    "All fields are required.");

            loadAbsentSessions(request, studentId);

            request.getRequestDispatcher("/makeup-request.jsp")
                   .forward(request, response);
            return;
        }

        if (reason.trim().length() > 1000) {

            request.setAttribute("error",
                    "Reason cannot exceed 1000 characters.");

            loadAbsentSessions(request, studentId);

            request.getRequestDispatcher("/makeup-request.jsp")
                   .forward(request, response);
            return;
        }

        try {

            int sId = Integer.parseInt(sessionId.trim());

            if (sId <= 0) {
                throw new NumberFormatException();
            }

            LocalDate.parse(preferredDate.trim());

            MakeupRequestDAO dao = new MakeupRequestDAO();

            boolean result = dao.submitMakeupRequest(
                    studentId,
                    sId,
                    reason.trim(),
                    preferredDate.trim());

            if (result) {

                request.setAttribute("message",
                        "Makeup request submitted successfully!");

            } else {

                request.setAttribute("error",
                        "Request failed. Select an absent session or check whether a request already exists.");
            }

        } catch (NumberFormatException e) {

            request.setAttribute("error",
                    "Please select a valid session.");

        } catch (DateTimeParseException e) {

            request.setAttribute("error",
                    "Please enter a valid preferred date.");
        }

        // Reload dropdown after submission
        loadAbsentSessions(request, studentId);

        request.getRequestDispatcher("/makeup-request.jsp")
               .forward(request, response);
    }
}
