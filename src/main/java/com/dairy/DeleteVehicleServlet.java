package com.dairy;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
@WebServlet("/DeleteVehicleServlet")
public class DeleteVehicleServlet extends HttpServlet {

protected void doGet(HttpServletRequest req, HttpServletResponse res)
throws IOException {

String id=req.getParameter("id");

try{
Connection con=DBConnection.getConnection();

PreparedStatement ps=con.prepareStatement(
"DELETE FROM vehicles WHERE vehicleNo=?");

ps.setString(1,id);

int i=ps.executeUpdate();

if(i>0)
res.getWriter().print("Deleted");
else
res.getWriter().print("Error");

}catch(Exception e){
res.getWriter().print(e.getMessage());
}
}
}