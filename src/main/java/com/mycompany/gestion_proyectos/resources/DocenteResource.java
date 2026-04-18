package com.mycompany.gestion_proyectos.resources;

import com.mycompany.gestion_proyectos.modelo.Docente;
import com.mycompany.gestion_proyectos.service.DocenteService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("docentes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DocenteResource {

    private DocenteService docenteService = new DocenteService();

    @GET
    public List<Docente> getDocentes() {
        return docenteService.listarTodos();
    }

    @POST
    public Response crearDocente(Docente docente) {
        if (docente.getNombre() == null || docente.getCorreo() == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("El nombre y el correo son obligatorios").build();
        }
        
        docenteService.crear(docente);
        return Response.status(Response.Status.CREATED).entity(docente).build();
    }

    @DELETE
    @Path("{id}")
    public Response eliminarDocente(@PathParam("id") Long id) {
        Docente doc = docenteService.buscarPorId(id);
        if (doc == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Docente no encontrado").build();
        }
        docenteService.eliminar(id);
        return Response.ok("Docente eliminado correctamente").build();
    }
}