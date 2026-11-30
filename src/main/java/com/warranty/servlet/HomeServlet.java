
package com.warranty.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println("""
            <!DOCTYPE html>
            <html>
            <head>
                <title>WarrantyConnect</title>
            </head>
            <body>
                <h1>Welcome to WarrantyConnect!</h1>
                <h2>Our Java Web Application is Running.</h2>
                <p>Built using Core Java and Java Servlets.</p>
                <a href="signin">Go to Sign In</a>
            </body>
            </html>
            """);
    }
}
