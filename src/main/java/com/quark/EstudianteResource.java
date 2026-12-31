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



}
