package controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Enumeration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/headers")
public class HeaderController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HashMap<String, String> headers =
                new HashMap<>();

        Enumeration<String> nomes =
                req.getHeaderNames();

        while(nomes.hasMoreElements()) {

            String nome = nomes.nextElement();

            headers.put(
                    nome,
                    req.getHeader(nome)
            );
        }

        req.setAttribute("headers", headers);

        req.setAttribute(
                "ip",
                req.getRemoteAddr()
        );

        req.setAttribute(
                "httpVersion",
                req.getProtocol()
        );

        req.getRequestDispatcher(
                "/headers.jsp"
        ).forward(req, resp);
    }
}