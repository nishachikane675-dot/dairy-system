package com.dairy;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/TransportFetchRouteServlet")
public class TransportFetchRouteServlet extends HttpServlet {

protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws IOException {

response.setContentType("text/html");

try {

Connection con = DBConnection.getConnection();
Statement st = con.createStatement();
ResultSet rs = st.executeQuery("SELECT * FROM routes");

String data="";

while(rs.next()){
data+="<tr>";
data+="<td>"+rs.getString("routeName")+"</td>";
data+="<td>"+rs.getString("origin")+"</td>";
data+="<td>"+rs.getString("destination")+"</td>";
data+="<td>"+rs.getDouble("distance")+"</td>";
data+="<td>"+rs.getDouble("time")+"</td>";
data+="<td>"+rs.getString("frequency")+"</td>";
data+="</tr>";
}

response.getWriter().print(data);

} catch(Exception e){
e.printStackTrace();
response.getWriter().print("<tr><td colspan='6'>ERROR</td></tr>");
}
}
}