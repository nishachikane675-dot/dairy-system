package com.dairy;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CentralPaymentServlet")
public class CentralPaymentsServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int farmerId = Integer.parseInt(request.getParameter("farmer_id"));
        int amount = Integer.parseInt(request.getParameter("amount"));

        try(Connection con = DBConnection.getConnection()){
            String sql = "INSERT INTO records (farmer_id, farmer_name, liters, amount, status, date) VALUES (?, '', 0, ?, 'payment', NOW())";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, farmerId);
            ps.setInt(2, amount);
            ps.executeUpdate();
            response.sendRedirect("central.html?success=payment");
        } catch(Exception e){
            e.printStackTrace();
            response.sendRedirect("central.html?error=payment");
        }
    }
}