package com.dairy;

import java.io.*;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CentralOverviewServlet")
public class CentralOverviewServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        int totalMilk = 0, totalPayment = 0, farmers = 0;

        try(Connection con = DBConnection.getConnection()){
            ResultSet rs1 = con.createStatement().executeQuery("SELECT SUM(liters) FROM records WHERE status='milk'");
            if(rs1.next()) totalMilk = rs1.getInt(1);

            ResultSet rs2 = con.createStatement().executeQuery("SELECT SUM(amount) FROM records WHERE status='payment'");
            if(rs2.next()) totalPayment = rs2.getInt(1);

            ResultSet rs3 = con.createStatement().executeQuery("SELECT COUNT(DISTINCT farmer_name) FROM records WHERE farmer_name<>''");
            if(rs3.next()) farmers = rs3.getInt(1);

            out.print(totalMilk + "," + totalPayment + "," + farmers);

        } catch(Exception e){
            e.printStackTrace();
            out.print("0,0,0");
        }
    }
}