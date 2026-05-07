package com.dairy;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CentralCollectionServlet")
public class CentralCollectionServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String farmerName = request.getParameter("farmer");
        int liters = Integer.parseInt(request.getParameter("liters"));

        try(Connection con = DBConnection.getConnection()){
            String sql = "INSERT INTO records (farmer_id, farmer_name, liters, amount, status, date) VALUES (0, ?, ?, 0, 'milk', NOW())";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, farmerName);
            ps.setInt(2, liters);
            ps.executeUpdate();
            response.sendRedirect("central.html?success=milk");
        } catch(Exception e){
            e.printStackTrace();
            response.sendRedirect("central.html?error=milk");
        }
    }
}