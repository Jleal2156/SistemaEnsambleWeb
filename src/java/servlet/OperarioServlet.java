package servlet;

import dao.OperarioDAO;
import modelo.Operario;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class OperarioServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String nombre = req.getParameter("nombre");
        String turno = req.getParameter("turno");

        if(nombre.isEmpty() || turno.isEmpty()){
            req.setAttribute("error", "Campos obligatorios");
            req.getRequestDispatcher("formulario.jsp").forward(req, res);
            return;
        }

        new OperarioDAO().insertar(new Operario(0, nombre, turno));
        res.sendRedirect("OperarioServlet");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setAttribute("lista", new OperarioDAO().listar());
        req.getRequestDispatcher("lista.jsp").forward(req, res);
        String accion = req.getParameter("accion");
        System.out.println("ACCION: " + req.getParameter("accion"));

if ("eliminar".equals(accion)) {
    int id = Integer.parseInt(req.getParameter("id"));
    new OperarioDAO().eliminar(id);
    res.sendRedirect("OperarioServlet");
    return;
}

 if (accion != null && accion.equals("editar")) {

        int id = Integer.parseInt(req.getParameter("id"));

        Operario op = new OperarioDAO().obtener(id);

        System.out.println("OPERARIO: " + op);

        req.setAttribute("operario", op);

        req.getRequestDispatcher("editar.jsp").forward(req, res);
        return;
    }

    // LISTAR NORMAL
    req.setAttribute("lista", new OperarioDAO().listar());
    req.getRequestDispatcher("lista.jsp").forward(req, res);
}
}


