package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.ProdutoCatalogoDTO;

import io.github.ojoseguilherme.model.Maquina;
import io.github.ojoseguilherme.service.MaquinaService;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/catalogo")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@PermitAll
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "1. Catálogo")
public class CatalogoResource {

    @Inject
    MaquinaService maquinaService;

    @GET
    @Path("/produtos")
    public Response buscarTodosProdutos(
            @jakarta.ws.rs.QueryParam("nome") String nome,
            @jakarta.ws.rs.QueryParam("nomeMarca") String nomeMarca,
            @jakarta.ws.rs.QueryParam("nomeTipoMaquina") String nomeTipoMaquina) {
        
        List<Maquina> maquinas = maquinaService.findByFiltro(nome, nomeMarca, nomeTipoMaquina);

        List<ProdutoCatalogoDTO> produtos = maquinas.stream()
                .map(this::toDTO)
                .toList();
        return Response.ok(produtos).build();
    }

    @GET
    @Path("/produtos/{id}")
    public Response buscarProdutoPorId(@PathParam("id") Long id) {
        Maquina maquina = maquinaService.findById(id);
        if (maquina == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(toDTO(maquina)).build();
    }



    private ProdutoCatalogoDTO toDTO(Maquina m) {
        String marcaNome = m.getMarca() != null ? m.getMarca().getNome() : "Sem Marca";
        String tipoNome = m.getTipoMaquina() != null ? m.getTipoMaquina().name() : "PADRÃO";
        
        return new ProdutoCatalogoDTO(
                m.getId(),
                m.getNome(),
                marcaNome,
                tipoNome,
                m.getPreco(),
                m.getEstoque()
        );
    }
}
