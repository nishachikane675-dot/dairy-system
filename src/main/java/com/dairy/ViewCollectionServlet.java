package com.dairy;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewCollectionServlet")
public class ViewCollectionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        PrintWriter out = response.getWriter();

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM collection ORDER BY id DESC");

            StringBuilder table = new StringBuilder();

            while (rs.next()) {
                table.append("<tr>");
                table.append("<td>").append(rs.getString("farmer_name")).append("</td>");
                table.append("<td>").append(rs.getDouble("quantity")).append("</td>");
                table.append("<td>").append(rs.getString("date")).append("</td>");
                table.append("<td>").append(rs.getString("quality")).append("</td>");
                table.append("<td><button onclick='deleteCollection(")
                     .append(rs.getInt("id"))
                     .append(")'>Delete</button></td>");
                table.append("</tr>");
            }

            out.print(table.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}