package com.job.servlet;

import java.io.*;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.job.util.DBConnection;

@WebServlet("/EditApplicationServlet")
public class EditApplicationServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isEmpty()) {
            response.sendRedirect("ViewApplicationsServlet");
            return;
        }

        int id = Integer.parseInt(idStr);
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT APPLICATIONID, APPLICANTNAME, POSITION, EMAIL, STATUS FROM applications WHERE APPLICATIONID=?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h1>Edit Application</h1>");
                out.println("<form action='UpdateApplicationServlet' method='post'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("Name: <input type='text' name='applicantname' value='" + rs.getString("APPLICANTNAME") + "' required><br>");
                out.println("Position: <input type='text' name='position' value='" + rs.getString("POSITION") + "' required><br>");
                out.println("Email: <input type='email' name='email' value='" + rs.getString("EMAIL") + "' required><br>");
                out.println("Status: <input type='text' name='status' value='" + rs.getString("STATUS") + "' required><br>");
                out.println("<input type='submit' value='Update'>");
                out.println("</form>");
            }

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e + "</p>");
        }

        out.println("<br><a href='ViewApplicationsServlet'>Back to List</a>");
    }
}