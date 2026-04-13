package webapp;

import datos.EquipoDao;
import dominio.Equipo;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/ServletControlador")
public class ServletControlador extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");


        if (accion != null) {
            switch (accion) {
                case "editar":
                    this.editarEquipo(request, response);
                    break;
                case "eliminar":
                    String idEquipoStr = request.getParameter("id");

                    if (idEquipoStr == null || idEquipoStr.trim().isEmpty()) {
                        System.out.println("Error: ID de equipo no proporcionado o vacío.");
                        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de equipo no válido.");
                        break;
                    }
                    try {
                        int idEquipo = Integer.parseInt(idEquipoStr.trim());
                        this.eliminarEquipo(request, response, idEquipo);
                    } catch (NumberFormatException e) {
                        System.out.println("Error: ID de equipo con formato inválido. " + e.getMessage());
                        response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Formato de ID de equipo no válido.");
                    }
                    break;
                default:
                    this.accionDefault(request, response);
            }
        } else {
            this.accionDefault(request, response);
        }
    }

    private void accionDefault(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Equipo> equipos = new EquipoDao().listar();
        System.out.println("equipos = " + equipos);
        HttpSession sesion = request.getSession();
        sesion.setAttribute("equipos", equipos);
        sesion.setAttribute("totalEquipo", equipos.size());

        response.sendRedirect("equipo.jsp");
    }

    private void editarEquipo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //recuperamos el id del equipo
        int idEquipo = Integer.parseInt(request.getParameter("id"));
        Equipo equipo = new EquipoDao().encontrar(new Equipo(idEquipo));
        request.setAttribute("equipo", equipo);
        String jspEditar = "/WEB-INF/paginas/equipo/editarEquipo.jsp";
        request.getRequestDispatcher(jspEditar).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion != null) {
            switch (accion) {
                case "insertar":
                    this.insertarEquipo(request, response);
                    break;
                case "modificar":
                    this.modificarEquipo(request, response);
                    break;
                default:
                    this.accionDefault(request, response);
            }
        } else {
            this.accionDefault(request, response);
        }
    }

    private void insertarEquipo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //recuperamos los valores del formulario agregarEquipo
        String marca = request.getParameter("marca");
        String modelo = request.getParameter("modelo");
        String tipo = request.getParameter("tipo");
        String descripcion_falla = request.getParameter("descripcion_falla");

        //Creamos el objeto de Persona (modelo)
        Equipo equipo = new Equipo(marca, modelo, tipo, descripcion_falla);

        //Insertamos el nuevo objeto en la base de datos
        int registrosModificados = new EquipoDao().insertar(equipo);
        System.out.println("registrosModificados = " + registrosModificados);

        //Redirigimos hacia accion por default
        this.accionDefault(request, response);
    }

    private void modificarEquipo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener y validar el ID del equipo

        String idStr = request.getParameter("id");
        int idEquipo = (idStr != null && !idStr.isEmpty()) ? Integer.parseInt(idStr.trim()) : 0;

        if (idEquipo == 0 ) {
            System.out.println("Error: ID de equipo no proporcionado o vacío.");
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "ID de equipo no válido.");
            return;
        }

        // Obtener y validar otros parámetros
        String marca = request.getParameter("marca");
        String modelo = request.getParameter("modelo");
        String tipo = request.getParameter("tipo");
        String descripcion_falla = request.getParameter("descripcion_falla");

        if (marca == null || marca.trim().isEmpty() ||
                modelo == null || modelo.trim().isEmpty() ||
                tipo == null || tipo.trim().isEmpty() ||
                descripcion_falla == null || descripcion_falla.trim().isEmpty()) {

            System.out.println("Error: Uno o más campos están vacíos.");
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Todos los campos son obligatorios.");
            return;
        }

        // Crear objeto de equipo
        Equipo equipo = new Equipo(idEquipo, marca.trim(), modelo.trim(), tipo.trim(), descripcion_falla.trim());

        // Modificar el objeto en la base de datos con manejo de errores
        int registrosModificados = 0;
        try {
            registrosModificados = new EquipoDao().actualizar(equipo);
            System.out.println("Registros modificados = " + registrosModificados);
        } catch (Exception e) {
            System.out.println("Error al actualizar el equipo: " + e.getMessage());
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al actualizar el equipo.");
            return;
        }

        // Redirigir a la acción por defecto si la actualización fue exitosa
        this.accionDefault(request, response);
    }

    private void eliminarEquipo(HttpServletRequest request, HttpServletResponse response, int idEquipo2)
            throws ServletException, IOException {
        Equipo equipo = new Equipo(idEquipo2);

        //Eliminamos el objeto en la base de datos
        int registrosModificados = new EquipoDao().eliminar(equipo);
        System.out.println("registrosModificados = " + registrosModificados);

        //Redirigimos hacia accion por default
        this.accionDefault(request, response);
    }
}
