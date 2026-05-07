package com.dairy;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.time.LocalDate;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/FarmerPaymentServlet")
public class FarmerPaymentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT amount, payment_date, status FROM payment WHERE farmer_id=? ORDER BY payment_date DESC"
            );
            ps.setInt(1, 1); // TODO: replace with session farmer_id

            ResultSet rs = ps.executeQuery();

            LocalDate today = LocalDate.now();
            boolean hasData = false;

            while(rs.next()){
                hasData = true;

                double amount = rs.getDouble("amount");
                LocalDate payDate = rs.getDate("payment_date").toLocalDate();
                String status = rs.getString("status");

                String cls = "payment-past"; // default
                if(payDate.equals(today)) cls = "payment-today";
                else if(payDate.isAfter(today)) cls = "payment-upcoming";

                out.print(
                    "<div class='payment-card " + cls + "'>" +
                        "<h3>₹ " + amount + "</h3>" +
                        "<p>Date: " + payDate + "</p>" +
                        "<p>Status: " + status + "</p>" +
                    "</div>"
                );
            }

            if(!hasData){
                out.print("<p>No payments found</p>");
            }

        } catch(Exception e){
            e.printStackTrace();
            out.print("Error: " + e.getMessage());
        }
    }
}