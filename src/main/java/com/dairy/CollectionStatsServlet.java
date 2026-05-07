package com.dairy;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CollectionStatsServlet")
public class CollectionStatsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            // Calculate Stats
            ResultSet rsToday = st.executeQuery("SELECT SUM(quantity) AS todayTotal FROM collection WHERE date = CURDATE()");
            double todayTotal = 0;
            if(rsToday.next()) todayTotal = rsToday.getDouble("todayTotal");

            ResultSet rsWeek = st.executeQuery("SELECT SUM(quantity) AS weekTotal FROM collection WHERE YEARWEEK(date, 1) = YEARWEEK(CURDATE(), 1)");
            double weekTotal = 0;
            if(rsWeek.next()) weekTotal = rsWeek.getDouble("weekTotal");

            ResultSet rsFarmers = st.executeQuery("SELECT COUNT(DISTINCT farmer_name) AS totalFarmers FROM collection");
            int totalFarmers = 0;
            if(rsFarmers.next()) totalFarmers = rsFarmers.getInt("totalFarmers");

            // Save stats in session (or as attributes) so JS can read
            request.getSession().setAttribute("todayTotal", todayTotal);
            request.getSession().setAttribute("weekTotal", weekTotal);
            request.getSession().setAttribute("totalFarmers", totalFarmers);

            // Recent Collections Table Rows
            ResultSet rsRecent = st.executeQuery("SELECT * FROM collection ORDER BY id DESC LIMIT 5");
            StringBuilder recent = new StringBuilder();
            while(rsRecent.next()) {
                recent.append("<tr>");
                recent.append("<td>").append(rsRecent.getString("farmer_name")).append("</td>");
                recent.append("<td>").append(rsRecent.getDouble("quantity")).append("</td>");
                recent.append("<td>").append(rsRecent.getString("date")).append("</td>");
                recent.append("<td>").append(rsRecent.getString("quality")).append("</td>");
                recent.append("<td><button onclick='deleteCollection(")
                      .append(rsRecent.getInt("id"))
                      .append(")'>Delete</button></td>");
                recent.append("</tr>");
            }

            out.print(recent.toString());

        } catch(Exception e){
            e.printStackTrace();
            out.print("<tr><td colspan='5' style='text-align:center;color:red;'>Error loading data</td></tr>");
        }
    }
}