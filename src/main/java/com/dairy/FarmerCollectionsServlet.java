package com.dairy;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/FarmerCollectionsServlet")
public class FarmerCollectionsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        PrintWriter out = res.getWriter();

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM milk_collection WHERE farmer_id=1 ORDER BY id DESC"
            );

            boolean hasData = false;

            while(rs.next()){
                hasData = true;

                out.print("<tr>");
                out.print("<td>"+rs.getString("collection_date")+"</td>");
                out.print("<td>"+rs.getString("collection_time")+"</td>");
                out.print("<td>"+rs.getDouble("quantity")+"</td>");
                out.print("<td>"+rs.getDouble("fat_content")+"</td>");
                out.print("<td>"+rs.getString("status")+"</td>");
                out.print("<td><button onclick='deleteCollection("+rs.getInt("id")+")'>Delete</button></td>");
                out.print("</tr>");
            }

            if(!hasData){
                out.print("<tr><td colspan='6'>No data found</td></tr>");
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}