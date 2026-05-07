package com.dairy;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AddCollectionServlet")
public class AddCollectionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String name = request.getParameter("farmerName");
        String qtyStr = request.getParameter("quantity");
        String date = request.getParameter("collectionDate");
        String quality = request.getParameter("quality");

        try {
            double qty = Double.parseDouble(qtyStr);

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO collection(farmer_name, quantity, date, quality) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setDouble(2, qty);
            ps.setString(3, date);
            ps.setString(4, quality);

            ps.executeUpdate();

            response.sendRedirect("collection.html");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}