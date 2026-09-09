package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.CorpoMaquinaRequestDTO;
import io.github.ojoseguilherme.mapper.CorpoMaquinaMapper;
import io.github.ojoseguilherme.model.CorpoMaquina;
import io.github.ojoseguilherme.service.CorpoMaquinaService;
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

@Path("/corpos-maquina")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "9. Admin - Corpos de Máquina")
public class CorpoMaquinaResource {

    @Inject
    CorpoMaquinaService service;

    @GET
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarTodos() {
        return Response.ok(service.findAll()
                .stream()
                .map(c -> CorpoMaquinaMapper.toResponseDTO(c))
                .toList()).build();
    }

    @GET
    @Path("/find/bateria/{idBateria}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPelaBateria(@PathParam("idBateria") Long idBateria) {
        if (idBateria == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        return Response.ok(service.findByBateria(idBateria)
                .stream()
                .map(c -> CorpoMaquinaMapper.toResponseDTO(c))
                .toList()).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        CorpoMaquina corpoMaquina = service.findById(id);
        if (corpoMaquina == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(CorpoMaquinaMapper.toResponseDTO(corpoMaquina)).build();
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
    public Response incluir(@Valid CorpoMaquinaRequestDTO dto) {
        CorpoMaquina corpoMaquina = service.create(CorpoMaquinaMapper.toEntity(dto));
        return Response.status(Status.CREATED).entity(CorpoMaquinaMapper.toResponseDTO(corpoMaquina)).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response alterar(@PathParam("id") Long id, @Valid CorpoMaquinaRequestDTO dto) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        service.update(id, CorpoMaquinaMapper.toEntity(dto));
        return Response.noContent().build();
    }
}