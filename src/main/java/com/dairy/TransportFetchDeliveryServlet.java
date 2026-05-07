package com.dairy;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/TransportFetchDeliveryServlet")
public class TransportFetchDeliveryServlet extends HttpServlet {

protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws IOException {

response.setContentType("text/html");

try {

Connection con = DBConnection.getConnection();
Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM deliveries");

String data="";

while(rs.next()){
data+="<tr>";
data+="<td>"+rs.getDate("deliveryDate")+"</td>";
data+="<td>"+rs.getString("vehicle")+"</td>";
data+="<td>"+rs.getString("route")+"</td>";
data+="<td>"+rs.getDouble("quantity")+"</td>";
data+="<td>"+rs.getString("customerName")+"</td>";
data+="<td>"+rs.getString("status")+"</td>";
data+="</tr>";
}

response.getWriter().print(data);

} catch(Exception e){
e.printStackTrace();
response.getWriter().print("<tr><td colspan='6'>ERROR</td></tr>");
}
}
}