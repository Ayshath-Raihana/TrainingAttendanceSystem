
package com.mvc.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mvc.dao.MakeupRequestDAO;
import com.mvc.model.MakeupRequest;

@WebServlet("/MakeupHistoryServlet")
public class MakeupHistoryServlet extends HttpServlet {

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

        MakeupRequestDAO dao = new MakeupRequestDAO();

        List<MakeupRequest> requests =
                dao.getRequestsByStudent(studentId);

        request.setAttribute("requests", requests);

        request.getRequestDispatcher("/makeup-history.jsp")
               .forward(request, response);
    }
}
