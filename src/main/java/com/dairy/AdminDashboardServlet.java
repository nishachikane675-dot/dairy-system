package com.dairy;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;
import java.util.*;

@WebServlet("/AdminDashboard")
public class AdminDashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int totalFarmers = 0;
        int todaysCollection = 0;
        int transportVehicles = 0;
        int processingUnits = 0;
        List<Map<String,Object>> recentCollections = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/dairydb", "root", "password");
            Statement stmt = con.createStatement();

            // Total farmers
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM farmer");
            if(rs.next()) totalFarmers = rs.getInt("total");

            // Today's collection
            rs = stmt.executeQuery("SELECT SUM(quantity) AS total FROM milk_collection WHERE collection_date=CURDATE()");
            if(rs.next()) todaysCollection = rs.getInt("total");

            // Transport vehicles
            rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM transport");
            if(rs.next()) transportVehicles = rs.getInt("total");

            // Processing units (if table exists)
            rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM processing");
            if(rs.next()) processingUnits = rs.getInt("total");

            // Recent milk collections
            rs = stmt.executeQuery(
                "SELECT f.name, m.quantity, m.fat_content, m.collection_date " +
                "FROM milk_collection m " +
                "JOIN farmer f ON m.farmer_id=f.id " +
                "ORDER BY m.collection_date DESC, m.collection_time DESC LIMIT 5"
            );

            while(rs.next()){
                Map<String,Object> row = new HashMap<>();
                row.put("farmer", rs.getString("name"));
                row.put("quantity", rs.getInt("quantity"));
                row.put("fat", rs.getDouble("fat_content"));
                row.put("date", rs.getDate("collection_date"));
                recentCollections.add(row);
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }

        // --- Start HTML Output ---
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'><meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Admin Dashboard | Dairy Management</title>");
        out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css'>");
        out.println("<style>");
        out.println("body{display:flex; background:#f4f6f9; font-family:Arial,sans-serif;}");
        out.println(".sidebar{width:220px; background:#1e3a8a; color:white; height:100vh; padding:20px;}");
        out.println(".sidebar h2{text-align:center; margin-bottom:30px;}");
        out.println(".sidebar ul{list-style:none;}");
        out.println(".sidebar ul li{padding:12px;margin:10px 0; cursor:pointer; border-radius:5px; transition:all 0.3s;}");
        out.println(".sidebar ul li:hover{background:#2563eb;}");
        out.println(".sidebar ul li.active{background:#3b82f6;}");
        out.println(".main{flex:1;padding:20px;}");
        out.println(".header{display:flex;justify-content:space-between;align-items:center;margin-bottom:20px;}");
        out.println(".header h1{color:#1e3a8a;}");
        out.println(".cards{display:grid;grid-template-columns:repeat(auto-fit,minmax(200px,1fr));gap:20px;}");
        out.println(".card{background:white;padding:20px;border-radius:10px;box-shadow:0 4px 10px rgba(0,0,0,0.1);text-align:center; transition:all 0.3s;}");
        out.println(".card:hover{transform:translateY(-5px); box-shadow:0 8px 20px rgba(0,0,0,0.2);}");
        out.println(".card h3{margin-bottom:10px;color:#333;}");
        out.println(".card p{font-size:22px;font-weight:bold;color:#16a34a;}");
        out.println(".table-section{margin-top:30px;background:white;padding:20px;border-radius:10px;box-shadow:0 4px 10px rgba(0,0,0,0.1);}");
        out.println("table{width:100%;border-collapse:collapse;}");
        out.println("table th,table td{padding:10px;border-bottom:1px solid #ddd;text-align:left;}");
        out.println("table th{background:#1e3a8a;color:white;}");
        out.println(".logout{background:red;color:white;border:none;padding:8px 14px;cursor:pointer;border-radius:5px;}");
        out.println(".logout:hover{background:darkred;}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        // Sidebar
        out.println("<div class='sidebar'>");
        out.println("<h2>Dairy Admin</h2>");
        out.println("<ul>");
        out.println("<li class='active'><i class='fas fa-home'></i> Dashboard</li>");
        out.println("<li><i class='fas fa-user'></i> Farmers</li>");
        out.println("<li><i class='fas fa-droplet'></i> Milk Collection</li>");
        out.println("<li><i class='fas fa-truck'></i> Transport</li>");
        out.println("<li><i class='fas fa-chart-line'></i> Reports</li>");
        out.println("</ul></div>");

        // Main
        out.println("<div class='main'>");
        out.println("<div class='header'><h1>Admin Dashboard</h1>");
        out.println("<form action='login.html'><button class='logout'>Logout</button></form></div>");

        // Cards
        out.println("<div class='cards'>");
        out.println("<div class='card'><h3>Total Farmers</h3><p>" + totalFarmers + "</p></div>");
        out.println("<div class='card'><h3>Today's Collection</h3><p>" + todaysCollection + " L</p></div>");
        out.println("<div class='card'><h3>Transport Vehicles</h3><p>" + transportVehicles + "</p></div>");
        out.println("<div class='card'><h3>Processing Units</h3><p>" + processingUnits + "</p></div>");
        out.println("</div>");

        // Table
        out.println("<div class='table-section'>");
        out.println("<h2>Recent Milk Collection</h2>");
        out.println("<table><tr><th>Farmer</th><th>Quantity</th><th>Fat %</th><th>Date</th></tr>");
        for(Map<String,Object> r : recentCollections){
            out.println("<tr>");
            out.println("<td>" + r.get("farmer") + "</td>");
            out.println("<td>" + r.get("quantity") + " L</td>");
            out.println("<td>" + r.get("fat") + "</td>");
            out.println("<td>" + r.get("date") + "</td>");
            out.println("</tr>");
        }
        out.println("</table></div>");
        out.println("</div>"); // main
        out.println("</body></html>");
        out.close();
    }
}