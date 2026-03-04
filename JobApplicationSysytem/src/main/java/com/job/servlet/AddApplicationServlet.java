package com.job.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.job.util.DBConnection;

@WebServlet("/AddApplicationServlet")
public class AddApplicationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("applicantname");
        String position = request.getParameter("position");
        String email = request.getParameter("email");
        String status = request.getParameter("status");

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO applications(applicantname, position, email, status) VALUES (?, ?, ?, ?)"
            );

            ps.setString(1, name);
            ps.setString(2, position);
            ps.setString(3, email);
            ps.setString(4, status);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("ViewApplicationsServlet?msg=added");
    }
}