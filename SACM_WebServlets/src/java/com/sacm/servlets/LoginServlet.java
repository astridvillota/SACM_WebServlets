package com.sacm.servlets;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("clave");

        if("admin".equals(usuario) && "1234".equals(clave)){
            request.setAttribute("usuario", usuario);
            RequestDispatcher dispatcher = request.getRequestDispatcher("bienvenida.jsp");
            dispatcher.forward(request, response);
        } else {
            response.sendRedirect("index.html");
        }
    }
}