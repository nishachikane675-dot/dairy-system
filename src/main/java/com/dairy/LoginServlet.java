package com.dairy;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    // ✅ Fix 1: Prevent blank page
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("login.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        // ✅ Fix 2: Role validation
        if (role == null || role.isEmpty()) {
            response.sendRedirect("login.html?error=role");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT role FROM users WHERE email=? AND password=?");

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String dbRole = rs.getString("role");

                // ✅ Fix 3: Role mismatch handling
                if (!dbRole.equalsIgnoreCase(role)) {
                    response.sendRedirect("login.html?error=role");
                    return;
                }

                // ✅ Fix 4: Session (important for future features)
                HttpSession session = request.getSession();
                session.setAttribute("userEmail", email);
                session.setAttribute("role", role);

                // ✅ Fix 5: Proper redirect with return
                switch (role.toLowerCase()) {
                    case "admin":
                        response.sendRedirect("adminDashboard.html");
                        return;
                    case "farmer":
                        response.sendRedirect("farmer.html");
                        return;
                    case "collection":
                        response.sendRedirect("collection.html");
                        return;
                    case "transport":
                        response.sendRedirect("transport.html");
                        return;
                    case "processing":
                        response.sendRedirect("processing.html");
                        return;
                    default:
                        response.sendRedirect("login.html?error=role");
                        return;
                }

            } else {
                // ✅ Fix 6: Invalid login
                response.sendRedirect("login.html?error=invalid");
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login.html?error=server");
        }
    }
}