package com.example.helloworld;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String hostname = InetAddress.getLocalHost().getHostName();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Hello World from Tomcat!</h1>");
        out.println("<h3>Hostname: " + hostname + "</h3>");
        out.println("</body></html>");
    }
}
