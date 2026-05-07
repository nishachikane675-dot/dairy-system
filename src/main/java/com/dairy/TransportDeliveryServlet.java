package com.dairy;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/TransportDeliveryServlet")
public class TransportDeliveryServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws IOException {

try {
Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"INSERT INTO deliveries(deliveryDate,vehicle,route,quantity,customerName,address,status) VALUES(?,?,?,?,?,?,?)"
);

// SAFE VALUES
String dateStr = request.getParameter("deliveryDate");
String vehicle = request.getParameter("vehicle");
String route = request.getParameter("route");
String qtyStr = request.getParameter("quantity");
String customerName = request.getParameter("customerName");
String address = request.getParameter("address");
String status = request.getParameter("status");

// DATE FIX
if(dateStr==null || dateStr.trim().equals("")){
response.getWriter().print("error: Please select date");
return;
}

// NUMBER FIX
double quantity = 0;
if(qtyStr!=null && !qtyStr.trim().equals("")){
quantity = Double.parseDouble(qtyStr);
}

// NULL FIX
vehicle = (vehicle==null)?"":vehicle;
route = (route==null)?"":route;
customerName = (customerName==null)?"":customerName;
address = (address==null)?"":address;
status = (status==null)?"Pending":status;

ps.setDate(1, Date.valueOf(dateStr));
ps.setString(2, vehicle);
ps.setString(3, route);
ps.setDouble(4, quantity);
ps.setString(5, customerName);
ps.setString(6, address);
ps.setString(7, status);

ps.executeUpdate();

response.getWriter().print("success");

} catch(Exception e){
e.printStackTrace();
response.getWriter().print("error: "+e.getMessage());
}
}
}