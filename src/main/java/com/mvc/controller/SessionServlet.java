
package com.mvc.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.SessionDAO;
import com.mvc.model.TrainingSession;

@WebServlet("/SessionServlet")
public class SessionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("studentId") == null ||
            !"student".equals(session.getAttribute("role")) ||
            session.getAttribute("batchId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        int batchId =
                (Integer) session.getAttribute("batchId");

        SessionDAO dao = new SessionDAO();

        List<TrainingSession> list =
                dao.viewSessionsByBatchId(batchId);

        request.setAttribute("sessions", list);

        request.getRequestDispatcher("/session-list.jsp")
        .forward(request, response);
    }
}
