package io.github.ojoseguilherme.resource;

//import org.jboss.logging.Logger;

import io.github.ojoseguilherme.dto.BateriaRequestDTO;
import io.github.ojoseguilherme.mapper.BateriaMapper;
import io.github.ojoseguilherme.model.Bateria;
import io.github.ojoseguilherme.service.BateriaService;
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

@Path("/baterias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "7. Admin - Baterias")
public class BateriaResource {

    @Inject
    BateriaService service;

    // private static final Logger LOG = Logger.getLogger(Bateria.class);

    @GET
    @RolesAllowed({ "MASTER", "ADMIN", "CLIENTE" })
    public Response buscarTodos() {
        // LOG.info("Buscando todas as baterias");
        // LOG.debug("Buscando todas as baterias");
        // LOG.trace("Buscando todas as baterias");
        // LOG.warn("Buscando todas as baterias");
        // LOG.error("Buscando todas as baterias");
        return Response.ok(service.findAll()
                .stream()
                .map(b -> BateriaMapper.toResponseDTO(b))
                .toList()).build();
    }

    @GET
    @Path("/find/{nome}")
    @RolesAllowed({ "MASTER", "ADMIN", "CLIENTE" })
    public Response buscarPeloNome(@PathParam("nome") String nome) {
        // LOG.info("Buscando bateria pelo nome: " + nome);
        if (nome == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        return Response.ok(service.findByNome(nome)
                .stream()
                .map(b -> BateriaMapper.toResponseDTO(b))
                .toList()).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN", "CLIENTE" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        Bateria bateria = service.findById(id);
        if (bateria == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(BateriaMapper.toResponseDTO(bateria)).build();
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
    public Response incluir(@Valid BateriaRequestDTO dto) {
        Bateria bateria = service.create(BateriaMapper.toEntity(dto));
        return Response.status(Status.CREATED).entity(BateriaMapper.toResponseDTO(bateria)).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response alterar(@PathParam("id") Long id, @Valid BateriaRequestDTO dto) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        service.update(id, BateriaMapper.toEntity(dto));
        return Response.noContent().build();
    }
}