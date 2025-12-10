package com.example.web;

import com.example.model.FileLogger;
import com.example.model.Logger;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class LogServlet extends HttpServlet {

    private Logger logger = new FileLogger();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String message = request.getParameter("message");

        if (message == null || message.trim().isEmpty()) {
            request.setAttribute("error", "Message cannot be empty.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        logger.log(message.trim());

        request.setAttribute("loggedMessage", message.trim());
        request.getRequestDispatcher("success.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
