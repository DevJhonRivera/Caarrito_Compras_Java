package com.dev.controlador;

import com.dev.jt.modelo.Cliente;
import com.dev.jt.modelo.dao.ClienteDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/ClienteControlador")

public class ClienteControlador extends HttpServlet {

    private String PagNuevo = "PagRegistrarCliente.jsp";

    private ClienteDAO cliDao = new ClienteDAO();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        String accion = request.getParameter("accion");

        if (accion == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        switch (accion) {
            case "nuevo":
                Nuevo(request, response);
                break;
            case "guardar":
                Guardar(request, response);
                break;
            default:
                response.sendRedirect("index.jsp");
                break;
        }
    }

    protected void Guardar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        Cliente obj = new Cliente();
        obj.setNombres(request.getParameter("nombres"));
        obj.setApellidos(request.getParameter("apellidos"));
        obj.setTelefono(request.getParameter("telefono"));
        obj.setCorreo(request.getParameter("correo"));
        obj.setPassword(request.getParameter("password"));

        System.out.println("=== DATOS RECIBIDOS ===");
        System.out.println(obj.getNombres());
        System.out.println(obj.getApellidos());
        System.out.println(obj.getTelefono());
        System.out.println(obj.getCorreo());
        System.out.println(obj.getPassword());
        
        if(cliDao.ExisteCorreo(obj.getCorreo().trim())== false){
            
                    int result = cliDao.Guardar(obj);

        if (result > 0) {
            request.getSession().setAttribute("success", "Cuenta registrada");
            response.sendRedirect("ClienteControlador?accion=nuevo");
            return;
        } else {
            request.getSession().setAttribute("error", "No se pudo registrar cuenta...");

        }
        }else{
            request.getSession().setAttribute("error", "El correo "+obj.getCorreo()+" ya se encuentra registrado !");
        }



        request.setAttribute("cliente", obj);
        request.getRequestDispatcher(PagNuevo).forward(request, response);

    }

    protected void Nuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        request.setAttribute("cliente", new Cliente());
        request.getRequestDispatcher(PagNuevo).forward(request, response);

    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
