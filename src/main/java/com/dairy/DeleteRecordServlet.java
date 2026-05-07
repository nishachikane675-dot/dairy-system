package com.dairy;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteRecordServlet")
public class DeleteRecordServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        try(Connection con = DBConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement("DELETE FROM records WHERE id=?");
            ps.setInt(1, id);
            int i = ps.executeUpdate();
            response.getWriter().print(i>0?"Deleted":"Error");
        } catch(Exception e){
            response.getWriter().print(e.getMessage());
        }
    }
}