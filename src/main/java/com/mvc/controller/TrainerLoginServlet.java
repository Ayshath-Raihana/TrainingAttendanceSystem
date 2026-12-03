
package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.TrainerDAO;
import com.mvc.model.Trainer;

@WebServlet("/TrainerLoginServlet")
public class TrainerLoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get email and password from login form
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validate input fields
        if (email == null || password == null ||
            email.trim().isEmpty() || password.trim().isEmpty()) {

            request.setAttribute("error",
                    "Please enter email and password.");

            request.getRequestDispatcher("/trainer-login.jsp")
                   .forward(request, response);

            return;
        }

        // Create TrainerDAO object
        TrainerDAO dao = new TrainerDAO();

        // Check trainer login
        Trainer trainer = dao.loginTrainer(
                email.trim(), password);

        if (trainer != null) {

            // Remove previous login session
            HttpSession oldSession = request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            // Create new trainer session
            HttpSession session = request.getSession(true);

            session.setAttribute("trainerId",
                    trainer.getTrainerId());

            session.setAttribute("trainerName",
                    trainer.getTrainerName());

            session.setAttribute("role", "trainer");

            // Redirect to trainer dashboard
            response.sendRedirect(
                    request.getContextPath()
                    + "/trainer-dashboard.jsp");

        } else {

            // Invalid login
            request.setAttribute("error",
                    "Invalid trainer email or password.");

            request.getRequestDispatcher("/trainer-login.jsp")
                   .forward(request, response);
        }
    }
}
