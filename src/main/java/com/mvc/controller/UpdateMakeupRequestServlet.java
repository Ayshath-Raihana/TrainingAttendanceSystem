
package com.mvc.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.MakeupRequestDAO;

@WebServlet("/UpdateMakeupRequestServlet")
public class UpdateMakeupRequestServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("trainerId") == null ||
            !"trainer".equals(session.getAttribute("role"))) {

            response.sendRedirect(
                    request.getContextPath() + "/trainer-login.jsp");
            return;
        }

        String requestId = request.getParameter("requestId");
        String status = request.getParameter("status");
        String trainerNote = request.getParameter("trainerNote");

        if (requestId == null || status == null ||
            trainerNote == null ||
            requestId.trim().isEmpty() ||
            trainerNote.trim().isEmpty()) {

            session.setAttribute("error",
                    "All fields are required.");

            response.sendRedirect(
                    request.getContextPath() + "/MakeupApprovalServlet");
            return;
        }

        if (!"Approved".equals(status) &&
            !"Rejected".equals(status)) {

            session.setAttribute("error",
                    "Invalid request status.");

            response.sendRedirect(
                    request.getContextPath() + "/MakeupApprovalServlet");
            return;
        }

        if (trainerNote.trim().length() > 1000) {

            session.setAttribute("error",
                    "Trainer note cannot exceed 1000 characters.");

            response.sendRedirect(
                    request.getContextPath() + "/MakeupApprovalServlet");
            return;
        }

        try {

            int id = Integer.parseInt(requestId.trim());

            if (id <= 0) {
                throw new NumberFormatException();
            }

            MakeupRequestDAO dao = new MakeupRequestDAO();

            boolean result = dao.updateRequestStatus(
                    id,
                    status,
                    trainerNote.trim());

            if (result) {

                session.setAttribute("message",
                        "Makeup request " + status + " successfully!");

            } else {

                session.setAttribute("error",
                        "Request could not be updated.");
            }

        } catch (NumberFormatException e) {

            session.setAttribute("error",
                    "Invalid request ID.");
        }

        response.sendRedirect(
                request.getContextPath() + "/MakeupApprovalServlet");
    }
}
