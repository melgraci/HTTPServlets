package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/session")
public class SessionController
        extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        Cookie[] cookies =
                req.getCookies();

        boolean encontrou = false;

        if (cookies != null) {

            for (Cookie c : cookies) {

                if (c.getName()
                        .equals("usuario")) {

                    encontrou = true;

                    req.setAttribute(
                            "mensagem",
                            "Bem-vindo de volta, usuário X"
                    );
                }
            }
        }

        if (!encontrou) {

            Cookie cookie =
                    new Cookie(
                            "usuario",
                            "X"
                    );

            resp.addCookie(cookie);

            req.setAttribute(
                    "mensagem",
                    "Primeira visita!"
            );
        }

        req.getRequestDispatcher(
                "/session.jsp"
        ).forward(req, resp);
    }
}