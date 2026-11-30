package com.warranty.servlet;

import com.warranty.service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final AuthService authService = new AuthService();

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        // Read the submitted registration fields.
        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try {
            // Validate, hash the password, and save the new user.
            boolean registered = authService.registerUser(
                    fullName,
                    email,
                    password,
                    role
            );

            if (registered) {
                response.sendRedirect(
                        request.getContextPath() + "/signin?registered=1"
                );
            } else {
                response.sendRedirect(
                        request.getContextPath() + "/signup?error=server"
                );
            }

        } catch (IllegalArgumentException e) {

            // Return the user to signup if the submitted data is invalid.
            response.sendRedirect(
                    request.getContextPath() + "/signup?error=invalid"
            );

        } catch (SQLException e) {

            // Log the database error without exposing details to the user.
            getServletContext().log("User registration failed.", e);

            if (isDuplicateEmail(e)) {
                response.sendRedirect(
                        request.getContextPath() + "/signup?error=exists"
                );
            } else {
                response.sendRedirect(
                        request.getContextPath() + "/signup?error=server"
                );
            }
        }
    }

    // Identify SQL Server errors caused by duplicate unique values.
    private boolean isDuplicateEmail(SQLException exception) {
        SQLException current = exception;

        while (current != null) {
            int errorCode = current.getErrorCode();

            if (errorCode == 2601 || errorCode == 2627) {
                return true;
            }

            current = current.getNextException();
        }

        return false;
    }
}
