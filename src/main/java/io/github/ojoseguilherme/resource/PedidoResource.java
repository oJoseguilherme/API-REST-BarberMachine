package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.PedidoRequestDTO;
import io.github.ojoseguilherme.mapper.PedidoMapper;
import io.github.ojoseguilherme.service.PedidoService;
import io.github.ojoseguilherme.service.ClienteService;
import io.github.ojoseguilherme.model.Cliente;
import io.github.ojoseguilherme.model.Pedido;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;

@Path("/pedidos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "13. Admin - Pedidos")
public class PedidoResource {

    @Inject
    PedidoService service;

    @Inject
    ClienteService clienteService;

    @GET
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarTodos() {
        return Response.ok(PedidoMapper.toResponseDTOs(service.findAll())).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        Pedido pedido = service.findById(id);
        if (pedido == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(PedidoMapper.toResponseDTO(pedido)).build();
    }

    @POST
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response incluir(@Valid PedidoRequestDTO dto) {
        Cliente cliente = clienteService.findById(dto.idCliente());
        if (cliente == null) {
            return Response.status(Status.BAD_REQUEST).build();
        }

        Pedido pedido = PedidoMapper.toEntity(dto, cliente);
        Pedido criado = service.create(pedido);
        return Response.status(Status.CREATED).entity(PedidoMapper.toResponseDTO(criado)).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response alterar(@PathParam("id") Long id, @Valid PedidoRequestDTO dto) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        Cliente cliente = clienteService.findById(dto.idCliente());
        if (cliente == null) {
            return Response.status(Status.BAD_REQUEST).build();
        }

        Pedido pedido = PedidoMapper.toEntity(dto, cliente);
        service.update(id, pedido);
        return Response.noContent().build();
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response deletar(@PathParam("id") Long id) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        service.delete(id);
        return Response.noContent().build();
    }
}
