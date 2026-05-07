package com.dairy;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/TransportVehicleServlet")
public class TransportVehicleServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws IOException {

response.setContentType("text/plain");

try {

Connection con = DBConnection.getConnection();

// GET VALUES
String vehicleNo = request.getParameter("vehicleNo");
String type = request.getParameter("type");
String capacityStr = request.getParameter("capacity");
String driverName = request.getParameter("driverName");
String phone = request.getParameter("phone");
String status = request.getParameter("status");

// DEBUG PRINT
System.out.println(vehicleNo + " " + type);

// NUMBER FIX
int capacity = 0;
if(capacityStr != null && !capacityStr.equals("")){
capacity = Integer.parseInt(capacityStr);
}

// INSERT
PreparedStatement ps = con.prepareStatement(
"INSERT INTO vehicles(vehicleNo,type,capacity,driverName,phone,status) VALUES(?,?,?,?,?,?)"
);

ps.setString(1, vehicleNo);
ps.setString(2, type);
ps.setInt(3, capacity);
ps.setString(4, driverName);
ps.setString(5, phone);
ps.setString(6, status);

ps.executeUpdate();

response.getWriter().print("Saved Successfully");

} catch(Exception e){
e.printStackTrace();
response.getWriter().print("ERROR: " + e.getMessage());
}
}
}