package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.MarcaRequestDTO;
import io.github.ojoseguilherme.mapper.MarcaMapper;
import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.service.MarcaService;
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

@Path("/marcas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "5. Admin - Marcas")
public class MarcaResource {

    @Inject
    MarcaService service;

    @GET
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarTodos() {
        return Response.ok(service.findAll()
                .stream()
                .map(m -> MarcaMapper.toResponseDTO(m))
                .toList()).build();
    }

    @GET
    @Path("/find/{nome}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloNome(@PathParam("nome") String nome) {
        if (nome == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(service.findByNome(nome)
                .stream()
                .map(e -> MarcaMapper.toResponseDTO(e))
                .toList()).build();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response buscarPeloId(@PathParam("id") Long id) {
        Marca marca = service.findById(id);
        if (marca == null) {
            return Response.status(Status.NOT_FOUND).build();
        }
        return Response.ok(MarcaMapper.toResponseDTO(marca)).build();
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
    public Response incluir(@Valid MarcaRequestDTO dto) {
        Marca marca = service.create(MarcaMapper.toEntity(dto));
        return Response.status(Status.CREATED).entity(MarcaMapper.toResponseDTO(marca)).build();

    }

    @PUT
    @Path("/{id}")
    @RolesAllowed({ "MASTER", "ADMIN" })
    public Response alterar(@PathParam("id") Long id, @Valid MarcaRequestDTO dto) {
        if (service.findById(id) == null) {
            return Response.status(Status.NOT_FOUND).build();
        }

        service.update(id, MarcaMapper.toEntity(dto));
        return Response.status(Status.NO_CONTENT).build();
    }

}
