package com.quark;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.List;



@Path("/estudiante")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {

    @GET
    public List<Estudiante> listar() {
        return Estudiante.listAll();
    }

    @GET
    @Path("/{id}")
    public Response obtener(@PathParam("id") Long id) {
        Estudiante estudiante = Estudiante.findById(id);
        if (estudiante == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(estudiante).build();
    }

    @POST
    @Transactional
    public Response registrar(Estudiante estudiante, @Context UriInfo uriInfo) {
        if (estudiante == null || estudiante.id != null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        estudiante.persist();
        URI location = uriInfo.getAbsolutePathBuilder()
                .path(String.valueOf(estudiante.id))
                .build();
        return Response.created(location).entity(estudiante).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response actualizar(@PathParam("id") Long id, Estudiante datos) {
        if (datos == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        Estudiante estudiante = Estudiante.findById(id);
        if (estudiante == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        estudiante.nombres = datos.nombres;
        estudiante.apellidos = datos.apellidos;
        estudiante.ci = datos.ci;
        estudiante.correo = datos.correo;
        estudiante.carrera = datos.carrera;
        estudiante.semestre = datos.semestre;

        return Response.ok(estudiante).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response eliminar(@PathParam("id") Long id) {
        boolean eliminado = Estudiante.deleteById(id);
        if (!eliminado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }

}
