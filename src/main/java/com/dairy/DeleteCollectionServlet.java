package com.dairy;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteCollectionServlet")
public class DeleteCollectionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        PrintWriter out = res.getWriter();

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM milk_collection WHERE id=?"
            );

            ps.setInt(1, id);

            ps.executeUpdate();

            out.print("Deleted");

        } catch(Exception e){
            e.printStackTrace();
            out.print("Error");
        }
    }
}