package servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String user = req.getParameter("user");
        String pass = req.getParameter("pass");

        if(user.equals("admin") && pass.equals("1234")){
            res.sendRedirect("dashboard.jsp");
        } else {
            req.setAttribute("error", "Credenciales incorrectas");
            req.getRequestDispatcher("login.jsp").forward(req, res);
        }
    }
}
