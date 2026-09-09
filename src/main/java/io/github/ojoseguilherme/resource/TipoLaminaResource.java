package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.model.TipoLamina;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/tipos-lamina")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "11. Admin - Tipos de Lâmina")
public class TipoLaminaResource {

  @GET
  @RolesAllowed({ "MASTER", "ADMIN" })
  public Response buscarTodos() {
    return Response.ok(TipoLamina.values()).build();
  }

  @GET
  @Path("/{id}")
  @RolesAllowed({ "MASTER", "ADMIN" })
  public Response buscarPeloId(@PathParam("id") Long id) {
    if (id == null) {
      return Response.status(Response.Status.BAD_REQUEST).entity("ID não pode ser null").build();
    }

    TipoLamina tipoLamina = TipoLamina.valueOf(id);
    if (tipoLamina == null) {
      return Response.status(Response.Status.NOT_FOUND).build();
    }

    return Response.ok(tipoLamina).build();
  }

  @GET
  @Path("/find/{nome}")
  @RolesAllowed({ "MASTER", "ADMIN" })
  public Response buscarPeloNome(@PathParam("nome") String nome) {
    if (nome == null) {
      return Response.status(Response.Status.BAD_REQUEST).entity("Nome nao pode ser null").build();
    }

    for (TipoLamina tipoLamina : TipoLamina.values()) {
      if (tipoLamina.getNOME().equalsIgnoreCase(nome)) {
        return Response.ok(tipoLamina).build();
      }
    }

    return Response.status(Response.Status.NOT_FOUND).build();
  }

}
