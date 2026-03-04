package com.job.servlet;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.job.model.Application;
import com.job.util.DBConnection;

@WebServlet("/ViewApplicationsServlet")
public class ViewApplicationsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>Job Applications</h1>");

        // Success messages
        String msg = request.getParameter("msg");
        if ("added".equals(msg)) {
            out.println("<p style='color:green;'>Application Added Successfully!</p>");
        } else if ("updated".equals(msg)) {
            out.println("<p style='color:green;'>Application Updated Successfully!</p>");
        }

        // Search form
        out.println("<form method='get' action='ViewApplicationsServlet'>");
        out.println("Search: <input type='text' name='search'>");
        out.println("<input type='submit' value='Search'>");
        out.println("</form><br>");

        String keyword = request.getParameter("search");
        List<Application> apps = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps;

            if (keyword != null && !keyword.isEmpty()) {
                ps = con.prepareStatement(
                    "SELECT APPLICATIONID, APPLICANTNAME, POSITION, EMAIL, STATUS " +
                    "FROM applications WHERE APPLICANTNAME LIKE ? OR POSITION LIKE ?"
                );
                ps.setString(1, "%" + keyword + "%");
                ps.setString(2, "%" + keyword + "%");
            } else {
                ps = con.prepareStatement(
                    "SELECT APPLICATIONID, APPLICANTNAME, POSITION, EMAIL, STATUS FROM applications"
                );
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Application app = new Application();
                app.setApplicationId(rs.getInt("APPLICATIONID"));
                app.setApplicantname(rs.getString("APPLICANTNAME"));
                app.setPosition(rs.getString("POSITION"));
                app.setEmail(rs.getString("EMAIL"));
                app.setStatus(rs.getString("STATUS"));
                apps.add(app);
            }

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e + "</p>");
        }

        // Display table
        out.println("<table border='1' style='width:80%; margin:auto;'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Position</th><th>Email</th><th>Status</th><th>Action</th></tr>");
        for (Application app : apps) {
            out.println("<tr>");
            out.println("<td>" + app.getApplicationId() + "</td>");
            out.println("<td>" + app.getApplicantname() + "</td>");
            out.println("<td>" + app.getPosition() + "</td>");
            out.println("<td>" + app.getEmail() + "</td>");
            out.println("<td>" + app.getStatus() + "</td>");
            out.println("<td>");
            out.println("<a href='EditApplicationServlet?id=" + app.getApplicationId() + "'>Edit</a> | ");
            out.println("<a href='DeleteApplicationServlet?id=" + app.getApplicationId() + "' onclick=\"return confirm('Are you sure?')\">Delete</a>");
            out.println("</td>");
            out.println("</tr>");
        }
        out.println("</table>");

        out.println("<br><a href='index.html'>Back to Dashboard</a>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response); // handle search
    }
}