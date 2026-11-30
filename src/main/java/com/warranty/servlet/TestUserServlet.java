
package com.warranty.servlet;

import com.warranty.model.User;
import com.warranty.service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Temporary endpoint to verify test user login and JWT generation.
 */
@WebServlet("/api/test-user")
public class TestUserServlet extends HttpServlet {

    // Reuse the authentication service.
    private final AuthService authService = new AuthService();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws ServletException, IOException {

        // Return JSON to the browser.
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (PrintWriter out = response.getWriter()) {

            // Authenticate the existing test customer.
            User user = authService.loginUser(
                    "testcustomer01@example.com",
                    "TestPassword@123"
            );

            if (user == null) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                out.println("{\"message\":\"Test user login failed\"}");
                return;
            }

            // Generate a JWT for the authenticated user.
            String token = com.warranty.security.JwtUtil.generateToken(user);

            // Return basic user details and token.
            out.println("{");
            out.println("\"message\":\"Test user found and authenticated\",");
            out.println("\"userId\":" + user.getUserId() + ",");
            out.println("\"fullName\":\"" + escapeJson(user.getFullName()) + "\",");
            out.println("\"email\":\"" + escapeJson(user.getEmail()) + "\",");
            out.println("\"role\":\"" + escapeJson(user.getRole()) + "\",");
            out.println("\"token\":\"" + token + "\"");
            out.println("}");
        } catch (Exception exception) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            throw new ServletException("Test-user endpoint failed.", exception);
        }
    }

    // Escape special JSON characters in user-provided text.
    private String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
