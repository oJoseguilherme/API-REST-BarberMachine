package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.CarregadorRequestDTO;
import io.github.ojoseguilherme.mapper.CarregadorMapper;
import io.github.ojoseguilherme.model.Carregador;
import io.github.ojoseguilherme.service.CarregadorService;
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

@Path("/carregadores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "8. Admin - Carregadores")
public class CarregadorResource {

    @Inject
    CarregadorService service;

    @GET
    @RolesAllowed({ "MASTER", "ADMIN", "CLIENTE" })
    public Response buscarTodos() {
        return Response.ok(service.findAll()
                .stream()
                .map(c -> CarregadorMapper.toResponseDTO(c))
                .toList()).build();
    }

    @GET
    @Path("/find/marca/{idMarca}")
    @RolesAllowed({ "MASTER", "ADMIN", "CLIENTE" })
    public Response buscarPelaMarca(@PathParam("idMarca") Long idMarca) {
        if (idMarca == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        return Response.ok(service.findByMarca(idMarca)
                .stream()
                .map(c -> CarregadorMapper.toResponseDTO(c))
                .toList()).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN", "CLIENTE" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        Carregador carregador = service.findById(id);
        if (carregador == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(CarregadorMapper.toResponseDTO(carregador)).build();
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

    @POST
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response incluir(@Valid CarregadorRequestDTO dto) {
        Carregador carregador = service.create(CarregadorMapper.toEntity(dto));
        return Response.status(Status.CREATED).entity(CarregadorMapper.toResponseDTO(carregador)).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response alterar(@PathParam("id") Long id, @Valid CarregadorRequestDTO dto) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        service.update(id, CarregadorMapper.toEntity(dto));
        return Response.noContent().build();
    }
}