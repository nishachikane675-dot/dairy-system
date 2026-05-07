package com.dairy;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/TransportFetchVehicleServlet")
public class TransportFetchVehicleServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html");

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM vehicles");

            String data = "";

            while (rs.next()) {
                data += "<tr>";
                data += "<td>" + rs.getString("vehicleNo") + "</td>";       // column name in DB
                data += "<td>" + rs.getString("type") + "</td>";
                data += "<td>" + rs.getInt("capacity") + "</td>";
                data += "<td>" + rs.getString("driverName") + "</td>";
                data += "<td>" + rs.getString("phone") + "</td>";          // include phone
                data += "<td>" + rs.getString("status") + "</td>";

                // Action buttons
                data += "<td>"
                    + "<button class='edit' onclick=\"editVehicle('"
                    + rs.getString("vehicleNo") + "','"
                    + rs.getString("type") + "','"
                    + rs.getInt("capacity") + "','"
                    + rs.getString("driverName") + "','"
                    + rs.getString("phone") + "','"
                    + rs.getString("status") + "')\">Edit</button> "
                    + "<button class='delete' onclick=\"deleteVehicle('"
                    + rs.getString("vehicleNo") + "')\">Delete</button>"
                    + "</td>";

                data += "</tr>";
            }
            response.getWriter().print(data);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().print("<tr><td colspan='6'>ERROR</td></tr>");
        }
    }
}