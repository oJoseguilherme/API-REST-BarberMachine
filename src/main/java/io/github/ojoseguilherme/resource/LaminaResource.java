package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.LaminaRequestDTO;
import io.github.ojoseguilherme.mapper.LaminaMapper;
import io.github.ojoseguilherme.model.Lamina;
import io.github.ojoseguilherme.service.LaminaService;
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

@Path("/laminas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "6. Admin - Lâminas")
public class LaminaResource {

    @Inject
    LaminaService service;

    @GET
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarTodos() {
        return Response.ok(service.findAll()
                .stream()
                .map(m -> LaminaMapper.toResponseDTO(m))
                .toList()).build();

    }

    @GET
    @Path("/find/{nome}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloNome(@PathParam("nome") String nome) {
        return Response.ok(service.findByNome(nome)
                .stream()
                .map(m -> LaminaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/find/marca/{idMarca}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPorMarca(@PathParam("idMarca") Long idMarca) {
        if (idMarca == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        return Response.ok(service.findByMarca(idMarca)
                .stream()
                .map(m -> LaminaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/find/tipoLamina/{idTipoLamina}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPorTipoLamina(@PathParam("idTipoLamina") Long idTipoLamina) {
        if (idTipoLamina == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        return Response.ok(service.findByTipoLamina(idTipoLamina)
                .stream()
                .map(m -> LaminaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/find/tipoMaquina/{idTipoMaquina}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPorTipoMaquina(@PathParam("idTipoMaquina") Long idTipoMaquina) {
        if (idTipoMaquina == null) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
        return Response.ok(service.findByTipoMaquina(idTipoMaquina)
                .stream()
                .map(m -> LaminaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        Lamina lamina = service.findById(id);
        if (lamina == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(LaminaMapper.toResponseDTO(lamina)).build();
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
    public Response incluir(@Valid LaminaRequestDTO dto) {
        Lamina lamina = service.create(LaminaMapper.toEntity(dto));
        return Response.status(Status.CREATED).entity(LaminaMapper.toResponseDTO(lamina)).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response alterar(@PathParam("id") Long id, @Valid LaminaRequestDTO dto) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        service.update(id, LaminaMapper.toEntity(dto));
        return Response.noContent().build();
    }

}
