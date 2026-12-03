
package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.AttendanceDAO;
import com.mvc.model.AttendanceSummary;

@WebServlet("/AttendanceSummaryServlet")
public class AttendanceSummaryServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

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

        AttendanceDAO dao = new AttendanceDAO();

        AttendanceSummary summary =
                dao.viewAttendanceSummary(studentId);

        request.setAttribute("summary", summary);

        request.getRequestDispatcher("/student-dashboard.jsp")
               .forward(request, response);
    }
}
