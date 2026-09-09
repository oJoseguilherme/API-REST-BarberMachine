package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.model.TipoMaquina;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/tipos-maquina")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "10. Admin - Tipos de Máquina")
public class TipoMaquinaResource {

    @GET
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarTodos() {
        return Response.ok(TipoMaquina.values()).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        if (id == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("ID nao pode ser null").build();
        }

        TipoMaquina tipoMaquina = TipoMaquina.valueOf(id);
        if (tipoMaquina == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(tipoMaquina).build();
    }

    @GET
    @Path("/find/{nome}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloNome(@PathParam("nome") String nome) {
        if (nome == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Nome nao pode ser null").build();
        }

        for (TipoMaquina tipoMaquina : TipoMaquina.values()) {
            if (tipoMaquina.getNome().equalsIgnoreCase(nome)) {
                return Response.ok(tipoMaquina).build();
            }
        }

        return Response.status(Response.Status.NOT_FOUND).build();
    }
}
