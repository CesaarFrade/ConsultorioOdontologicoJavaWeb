package servlets;

import com.mycompany.consultorioodontologico.logica.Controladora;
import com.mycompany.consultorioodontologico.logica.Paciente;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author César
 */
@WebServlet(name = "SvEditPacientes", urlPatterns = {"/SvEditPacientes"})
public class SvEditPacientes extends HttpServlet {
    Controladora controladora = new Controladora();
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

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
        int id = Integer.parseInt(request.getParameter("id"));
        Paciente pacienteEditar = controladora.traerPaciente(id);
        HttpSession miSesion = request.getSession();
        miSesion.setAttribute("pacienteEditar", pacienteEditar);
        response.sendRedirect("editarPaciente.jsp");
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
        Paciente paciente = (Paciente) request.getSession().getAttribute("pacienteEditar");
        String sexo = request.getParameter("sexo");
        String nombre = request.getParameter("nombre");
        String apellidos = request.getParameter("apellidos");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String fechaNac0 = request.getParameter("fechaNac");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date fechaNac = new Date();
        try {
            fechaNac = sdf.parse(fechaNac0);
        } catch (ParseException ex) {
            Logger.getLogger(SvOdontologos.class.getName()).log(Level.SEVERE, null, ex);
        }
        String obraSocial = request.getParameter("obraSocial");
        String tipoSangre = request.getParameter("tipoSangre");
        paciente.setApellidos(apellidos);
        paciente.setDireccion(direccion);
        paciente.setFechaNac(fechaNac);
        paciente.setNombre(nombre);
        paciente.setObraSocial(obraSocial);
        paciente.setSexo(sexo);
        paciente.setTelefono(telefono);
        paciente.setTipoSangre(tipoSangre);
        try {
            controladora.editarPaciente(paciente);
        } catch (Exception ex) {
            Logger.getLogger(SvEditPacientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        response.sendRedirect("SvPacientes");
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
