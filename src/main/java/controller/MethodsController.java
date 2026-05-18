package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/methods")
public class MethodsController
        extends HttpServlet {

    @Override
    protected void doOptions(HttpServletRequest req,
                             HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setHeader(
                "Allow",
                "GET, POST, PUT, DELETE, OPTIONS"
        );

        req.setAttribute(
                "methods",
                "GET, POST, PUT, DELETE, OPTIONS"
        );

        req.getRequestDispatcher(
                "/methods.jsp"
        ).forward(req, resp);
    }
}