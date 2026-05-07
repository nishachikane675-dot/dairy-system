package com.dairy;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/TransportRouteServlet")
public class TransportRouteServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws IOException {

try {
Connection con = DBConnection.getConnection();

PreparedStatement ps = con.prepareStatement(
"INSERT INTO routes(routeName,origin,destination,distance,time,frequency) VALUES(?,?,?,?,?,?)"
);

// SAFE VALUES
String routeName = request.getParameter("routeName");
String origin = request.getParameter("origin");
String destination = request.getParameter("destination");
String distanceStr = request.getParameter("distance");
String timeStr = request.getParameter("time");
String frequency = request.getParameter("frequency");

// NULL FIX
routeName = (routeName==null)?"":routeName;
origin = (origin==null)?"":origin;
destination = (destination==null)?"":destination;
frequency = (frequency==null)?"Daily":frequency;

// NUMBER FIX
double distance = 0;
double time = 0;

if(distanceStr!=null && !distanceStr.trim().equals("")){
distance = Double.parseDouble(distanceStr);
}

if(timeStr!=null && !timeStr.trim().equals("")){
time = Double.parseDouble(timeStr);
}

ps.setString(1, routeName);
ps.setString(2, origin);
ps.setString(3, destination);
ps.setDouble(4, distance);
ps.setDouble(5, time);
ps.setString(6, frequency);

ps.executeUpdate();

response.getWriter().print("success");

} catch(Exception e){
e.printStackTrace();
response.getWriter().print("error: "+e.getMessage());
}
}
}