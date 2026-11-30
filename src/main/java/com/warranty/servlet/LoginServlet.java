
package com.warranty.servlet;

import com.warranty.model.User;
import com.warranty.security.JwtUtil;
import com.warranty.service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Handles user login requests and creates JWT authentication cookies.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // Reuse the authentication service.
    private final AuthService authService = new AuthService();

    // Name of the authentication cookie.
    private static final String AUTH_COOKIE = "WC_AUTH";

    /**
     * Processes login form submissions.
     */
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        // Read the submitted login details.
        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            // Verify the user's email and password.
            User user = authService.loginUser(email, password);

            if (user == null) {
                response.sendRedirect(
                        request.getContextPath() + "/signin?error=invalid"
                );
                return;
            }

            // Generate a JWT for the authenticated user.
            String token = JwtUtil.generateToken(user);

            // Set the cookie path to this application.
            String cookiePath = request.getContextPath().isEmpty()
                    ? "/"
                    : request.getContextPath();

            // Create an HttpOnly cookie with a one-hour lifetime.
            String cookie = AUTH_COOKIE + "=" + token
                    + "; Path=" + cookiePath
                    + "; Max-Age=3600"
                    + "; HttpOnly"
                    + "; SameSite=Strict";

            // Require HTTPS for the cookie outside local development.
            if (request.isSecure()) {
                cookie += "; Secure";
            }

            // Send the authentication cookie to the browser.
            response.addHeader("Set-Cookie", cookie);

            // Prevent sensitive authentication responses from being cached.
            response.setHeader("Cache-Control", "no-store");

            // Redirect the authenticated user to the home page.
            response.sendRedirect(request.getContextPath() + "/home");

        } catch (SQLException exception) {

            // Log the technical error on the server.
            getServletContext().log("Login database error.", exception);

            // Return a generic error without exposing database details.
            response.sendRedirect(
                    request.getContextPath() + "/signin?error=server"
            );
        }
    }
}
