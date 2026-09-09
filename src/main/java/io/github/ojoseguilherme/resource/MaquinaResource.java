package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.MaquinaRequestDTO;
import io.github.ojoseguilherme.mapper.MaquinaMapper;
import io.github.ojoseguilherme.model.Maquina;
import io.github.ojoseguilherme.service.MaquinaService;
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

@Path("/maquinas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "4. Admin - Máquinas")
public class MaquinaResource {

    @Inject
    MaquinaService service;

    @GET
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarTodos() {
        return Response.ok(service.findAll()
                .stream()
                .map(m -> MaquinaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/find/{nome}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloNome(@PathParam("nome") String nome) {
        return Response.ok(service.findByNome(nome)
                .stream()
                .map(m -> MaquinaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/find/marca/{idMarca}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPorMarca(@PathParam("idMarca") Long idMarca) {
        if (idMarca == null) {
            return Response.status(Status.BAD_REQUEST).build();
        }

        return Response.ok(service.findByMarca(idMarca)
                .stream()
                .map(m -> MaquinaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/find/tipoMaquina/{idTipoMaquina}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPorTipoMaquina(@PathParam("idTipoMaquina") Long idTipoMaquina) {
        if (idTipoMaquina == null) {
            return Response.status(Status.BAD_REQUEST).build();
        }

        return Response.ok(service.findByTipoMaquina(idTipoMaquina)
                .stream()
                .map(m -> MaquinaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        Maquina maquina = service.findById(id);
        if (maquina == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(MaquinaMapper.toResponseDTO(maquina)).build();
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
    public Response incluir(@Valid MaquinaRequestDTO dto) {
        Maquina maquina = service.create(MaquinaMapper.toEntity(dto));
        return Response.status(Status.CREATED).entity(MaquinaMapper.toResponseDTO(maquina)).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response alterar(@PathParam("id") Long id, @Valid MaquinaRequestDTO dto) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        service.update(id, MaquinaMapper.toEntity(dto));
        return Response.noContent().build();
    }
}