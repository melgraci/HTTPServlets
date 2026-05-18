package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/request-body")
public class RequestBodyController
        extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String nome =
                req.getParameter("nome");

        String email =
                req.getParameter("email");

        String mensagem =
                req.getParameter("mensagem");

        req.setAttribute("nome", nome);

        req.setAttribute("email", email);

        req.setAttribute("mensagem",
                mensagem);

        req.getRequestDispatcher(
                "/request-body.jsp"
        ).forward(req, resp);
    }
}