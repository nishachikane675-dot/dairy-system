package com.dairy;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/FarmerOverviewServlet")
public class FarmerOverviewServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        PrintWriter out = res.getWriter();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "SELECT SUM(quantity), AVG(fat_content) FROM milk_collection WHERE farmer_id=?"
            );

            ps.setInt(1, 1);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                double totalMilk = rs.getDouble(1);
                double avgFat = rs.getDouble(2);

                // handle null case
                if(rs.wasNull()) totalMilk = 0;
                if(rs.wasNull()) avgFat = 0;

                out.print(totalMilk + "," + avgFat);
            } else {
                out.print("0,0");
            }

        } catch(Exception e){
            e.printStackTrace();
            out.print("0,0");
        }
    }
}