package com.mycompany.gestion_proyectos.resources;

import com.mycompany.gestion_proyectos.modelo.Estudiante;
import com.mycompany.gestion_proyectos.service.EstudianteService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {

    private EstudianteService estudianteService = new EstudianteService();

    // GET: Listar todos los estudiantes
    @GET
    public List<Estudiante> getEstudiantes() {
        return estudianteService.listarTodos();
    }

    // POST: Crear un nuevo estudiante
    @POST
    public Response crearEstudiante(Estudiante estudiante) {
        // Validar que no haya datos nulos (Requisito del PDF)
        if (estudiante.getNombre() == null || estudiante.getCorreo() == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("El nombre y el correo son obligatorios").build();
        }
        
        estudianteService.crear(estudiante);
        return Response.status(Response.Status.CREATED).entity(estudiante).build();
    }

    // DELETE: Eliminar un estudiante por su ID
    @DELETE
    @Path("{id}")
    public Response eliminarEstudiante(@PathParam("id") Long id) {
        Estudiante est = estudianteService.buscarPorId(id);
        if (est == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Estudiante no encontrado").build();
        }
        estudianteService.eliminar(id);
        return Response.ok("Estudiante eliminado correctamente").build();
    }
}