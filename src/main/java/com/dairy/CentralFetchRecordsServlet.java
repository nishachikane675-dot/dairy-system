package com.dairy;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CentralFetchRecordsServlet")
public class CentralFetchRecordsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        try(Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM records ORDER BY id DESC")) {

            StringBuilder data = new StringBuilder();
            while(rs.next()){
                data.append("<tr>");
                data.append("<td>").append(rs.getString("farmer_name")).append("</td>");
                data.append("<td>").append(rs.getInt("liters")).append("</td>");
                data.append("<td>").append(rs.getInt("amount")).append("</td>");
                data.append("<td>").append(rs.getString("status")).append("</td>");
                data.append("<td><button onclick='deleteRecord(")
                    .append(rs.getInt("id"))
                    .append(")'>Delete</button></td>");
                data.append("</tr>");
            }

            response.getWriter().print(data.toString());

        } catch(Exception e){
            response.getWriter().print("<tr><td colspan='5'>Error loading records</td></tr>");
        }
    }
}