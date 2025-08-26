package iuh.fit.se;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.*;
import java.io.*;

@WebServlet(name="ParamServlet", urlPatterns="/bai4")
public class ParamServlet extends HttpServlet {
    private String username;

    @Override
    public void init(ServletConfig config) {
        username = config.getInitParameter("username");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        ServletContext ctx = getServletContext();
        String appTitle = ctx.getInitParameter("appTitle");

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<h1>" + appTitle + "</h1>");
        out.println("<p>Init-param username = " + username + "</p>");
    }
}
