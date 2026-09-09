package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.repository.ItemPedidoRepository;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/admin/relatorios")
@Produces(MediaType.APPLICATION_JSON)
@RolesAllowed({ "MASTER", "ADMIN" })
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "14. Relatórios")
public class RelatorioAdminResource {

    @Inject
    ItemPedidoRepository itemPedidoRepository;

    @GET
    @Path("/mais-vendidos")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response topSellers() {
        return Response.ok(itemPedidoRepository.findTopSellers()).build();
    }
}
