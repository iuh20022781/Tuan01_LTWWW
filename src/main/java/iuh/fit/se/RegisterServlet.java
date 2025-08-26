package iuh.fit.se;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

@WebServlet(name="RegisterServlet", urlPatterns="/bai5")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String name = req.getParameter("name");
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String facebook = req.getParameter("facebook");
        String bio = req.getParameter("bio");

        out.println("<h2>Thông tin đăng ký</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Username: " + username + "</p>");
        out.println("<p>Email: " + email + "</p>");
        out.println("<p>Facebook: " + facebook + "</p>");
        out.println("<p>Bio: " + bio + "</p>");
    }
}
