
package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.StudentDAO;
import com.mvc.model.Student;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null ||
            email.trim().isEmpty() || password.isEmpty()) {

            request.setAttribute("error",
                    "Please enter email and password.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
            return;
        }

        StudentDAO dao = new StudentDAO();

        Student student = dao.loginStudent(
                email.trim(), password);

        if (student != null) {

            // Remove previous login session
            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            // Create new student session
            HttpSession session = request.getSession(true);

            session.setAttribute("studentId",
                    student.getStudentId());

            session.setAttribute("studentName",
                    student.getStudentName());

            session.setAttribute("batchId",
                    student.getBatchId());

            session.setAttribute("role", "student");

            response.sendRedirect(
                    request.getContextPath()
                    + "/AttendanceSummaryServlet");

        } else {

            request.setAttribute("error",
                    "Invalid email or password.");

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}
