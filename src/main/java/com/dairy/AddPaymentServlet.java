package com.dairy;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddPaymentServlet")
public class AddPaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        try {
            // Get parameters
            String amtStr = request.getParameter("amount");
            String date = request.getParameter("paymentDate");

            // Validation
            if(amtStr == null || amtStr.isEmpty() || date == null || date.isEmpty()) {
                out.print("ERROR: Missing fields");
                return;
            }

            double amount = Double.parseDouble(amtStr);

            // Get DB connection
            Connection con = DBConnection.getConnection();

            // Insert into payment table
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO payment (farmer_id, amount, payment_date, status) VALUES (?, ?, ?, ?)"
            );
            ps.setInt(1, 1);           // TODO: replace with session farmer_id later
            ps.setDouble(2, amount);
            ps.setString(3, date);
            ps.setString(4, "Pending"); // default status

            int result = ps.executeUpdate();

            if(result > 0){
                out.print("SUCCESS");
            } else {
                out.print("FAILED");
            }

        } catch(NumberFormatException nfe){
            out.print("ERROR: Invalid amount");
            nfe.printStackTrace();
        } catch(Exception e){
            out.print("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}