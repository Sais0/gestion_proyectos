package com.mycompany.gestion_proyectos.resources;

import com.mycompany.gestion_proyectos.modelo.Entregable;
import com.mycompany.gestion_proyectos.service.EntregableService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("entregables")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EntregableResource {

    private EntregableService entregableService = new EntregableService();

    @GET
    public List<Entregable> getEntregables() {
        return entregableService.listarTodos();
    }

    @POST
    public Response crearEntregable(Entregable entregable) {
        if (entregable.getEstado() == null || entregable.getActividad() == null || entregable.getEstudiante() == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Faltan datos obligatorios").build();
        }
        
        entregableService.crear(entregable);
        return Response.status(Response.Status.CREATED).entity(entregable).build();
    }

    @DELETE
    @Path("{id}")
    public Response eliminarEntregable(@PathParam("id") Long id) {
        Entregable ent = entregableService.buscarPorId(id);
        if (ent == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Entregable no encontrado").build();
        }
        entregableService.eliminar(id);
        return Response.ok("Entregable eliminado").build();
    }
}