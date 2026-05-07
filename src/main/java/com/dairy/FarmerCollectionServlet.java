package com.dairy;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/FarmerCollectionServlet")
public class FarmerCollectionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        try {
            String date = request.getParameter("collectionDate");
            String time = request.getParameter("collectionTime");
            String qtyStr = request.getParameter("collectionQuantity");
            String fatStr = request.getParameter("collectionFat");

            if(date==null || time==null || qtyStr==null || fatStr==null 
               || date.isEmpty() || time.isEmpty() || qtyStr.isEmpty() || fatStr.isEmpty()){
                out.print("ERROR: Missing fields");
                return;
            }

            double qty = Double.parseDouble(qtyStr);
            double fat = Double.parseDouble(fatStr);

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO milk_collection (farmer_id, collection_date, collection_time, quantity, fat_content, status) VALUES (?, ?, ?, ?, ?, ?)"
            );

            ps.setInt(1, 1); // TODO: replace with session farmer_id
            ps.setString(2, date);
            ps.setString(3, time);
            ps.setDouble(4, qty);
            ps.setDouble(5, fat);
            ps.setString(6, "Pending");

            int result = ps.executeUpdate();

            if(result > 0){
                out.print("SUCCESS");
            } else {
                out.print("FAILED: Not inserted");
            }

        } catch(NumberFormatException nfe){
            out.print("ERROR: Invalid number format");
            nfe.printStackTrace();
        } catch(Exception e){
            out.print("ERROR: "+e.getMessage());
            e.printStackTrace();
        }
    }
}