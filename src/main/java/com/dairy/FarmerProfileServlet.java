package com.dairy;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/FarmerProfileServlet")
public class FarmerProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) {

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM farmer WHERE id=1");

            PrintWriter out = res.getWriter();

            if(rs.next()){
                out.print("Name: "+rs.getString("name")+"<br>");
                out.print("Phone: "+rs.getString("phone")+"<br>");
                out.print("Email: "+rs.getString("email")+"<br>");
                out.print("Address: "+rs.getString("address"));
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}