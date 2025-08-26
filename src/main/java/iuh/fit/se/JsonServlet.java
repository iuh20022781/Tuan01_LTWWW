package iuh.fit.se;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebServlet(name="JsonServlet", urlPatterns="/bai3")
public class JsonServlet extends HttpServlet {
    static class User {
        public String name;
        public String email;
        public User(String n, String e){ name=n; email=e; }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        resp.setContentType("application/json; charset=UTF-8");
        ObjectMapper mapper = new ObjectMapper();
        User u = new User("Nguyen Van A","a@gmail.com");
        resp.getWriter().print(mapper.writeValueAsString(u));
    }
}
