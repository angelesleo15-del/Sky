/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.sena.usuarios;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "sv_login", urlPatterns = {"/sv_login"})
public class sv_login extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

 
        String correo = request.getParameter("correo");
        String clave = request.getParameter("clave");

        if (correo != null && clave != null) {
            if ("admin@test.com".equals(correo) && "1234".equals(clave)) {
                request.setAttribute("mensaje", "Login exitoso por GET. Bienvenido " + correo);
                request.getRequestDispatcher("bienvenido.jsp").forward(request, response);
            } else {
                request.setAttribute("mensaje", "Error en login (GET). Correo o clave incorrectos");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }
        } else {
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String correo = request.getParameter("correo");
        String clave = request.getParameter("clave");

        if ("admin@test.com".equals(correo) && "1234".equals(clave)) {
            request.setAttribute("mensaje", "Login exitoso por POST. Bienvenido " + correo);
            request.getRequestDispatcher("bienvenido.jsp").forward(request, response);
        } else {
            request.setAttribute("mensaje", "Error en login (POST). Correo o clave incorrectos");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
