package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.ClienteRequestDTO;
import io.github.ojoseguilherme.mapper.ClienteMapper;
import io.github.ojoseguilherme.model.Cliente;
import io.github.ojoseguilherme.service.ClienteService;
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

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "12. Admin - Clientes")
public class ClienteResource {

    @Inject
    ClienteService service;

    @GET
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarTodos() {
        return Response.ok(service.findAll()
                .stream()
                .map(ClienteMapper::toResponseDTO)
                .toList()).build();
    }

    @GET
    @Path("/find/{nome}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloNome(@PathParam("nome") String nome) {
        return Response.ok(service.findByNome(nome)
                .stream()
                .map(ClienteMapper::toResponseDTO)
                .toList()).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        Cliente cliente = service.findById(id);
        if (cliente == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        return Response.ok(ClienteMapper.toResponseDTO(cliente)).build();
    }

    @POST
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response incluir(@Valid ClienteRequestDTO dto) {
        Cliente cliente = service.create(ClienteMapper.toEntity(dto));
        return Response.status(Status.CREATED).entity(ClienteMapper.toResponseDTO(cliente)).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response alterar(@PathParam("id") Long id, @Valid ClienteRequestDTO dto) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        service.update(id, ClienteMapper.toEntity(dto));
        return Response.status(Status.NO_CONTENT).build();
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