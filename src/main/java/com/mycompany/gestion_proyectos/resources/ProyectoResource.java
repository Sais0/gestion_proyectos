package com.mycompany.gestion_proyectos.resources;

import com.mycompany.gestion_proyectos.modelo.Proyecto;
import com.mycompany.gestion_proyectos.service.ProyectoService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("proyectos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProyectoResource {

    private ProyectoService proyectoService = new ProyectoService();

    @GET
    public List<Proyecto> getProyectos() {
        return proyectoService.listarTodos();
    }

    @POST
    public Response crearProyecto(Proyecto proyecto) {
        // Validación obligatoria
        if (proyecto.getNombre() == null || proyecto.getDocente() == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Nombre y Docente son obligatorios").build();
        }
        
        proyectoService.crear(proyecto);
        return Response.status(Response.Status.CREATED).entity(proyecto).build();
    }

    @DELETE
    @Path("{id}")
    public Response eliminarProyecto(@PathParam("id") Long id) {
        Proyecto proy = proyectoService.buscarPorId(id);
        if (proy == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Proyecto no encontrado").build();
        }
        proyectoService.eliminar(id);
        return Response.ok("Proyecto eliminado correctamente").build();
    }
}