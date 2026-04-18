package com.mycompany.gestion_proyectos.resources;

import com.mycompany.gestion_proyectos.modelo.Actividad;
import com.mycompany.gestion_proyectos.service.ActividadService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("actividades")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ActividadResource {

    private ActividadService actividadService = new ActividadService();

    @GET
    public List<Actividad> getActividades() {
        return actividadService.listarTodos();
    }

    @POST
    public Response crearActividad(Actividad actividad) {
        if (actividad.getNombre() == null || actividad.getProyecto() == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Nombre y Proyecto son obligatorios").build();
        }
        
        actividadService.crear(actividad);
        return Response.status(Response.Status.CREATED).entity(actividad).build();
    }

    @DELETE
    @Path("{id}")
    public Response eliminarActividad(@PathParam("id") Long id) {
        Actividad act = actividadService.buscarPorId(id);
        if (act == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Actividad no encontrada").build();
        }
        actividadService.eliminar(id);
        return Response.ok("Actividad eliminada correctamente").build();
    }
}