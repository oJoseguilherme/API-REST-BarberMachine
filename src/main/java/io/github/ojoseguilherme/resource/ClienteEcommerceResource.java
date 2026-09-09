package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.model.Cliente;
import io.github.ojoseguilherme.model.Endereco;
import io.github.ojoseguilherme.model.ListaDesejo;
import io.github.ojoseguilherme.model.Maquina;
import io.github.ojoseguilherme.repository.ClienteRepository;
import io.github.ojoseguilherme.repository.EnderecoRepository;
import io.github.ojoseguilherme.repository.ListaDesejoRepository;
import io.github.ojoseguilherme.service.MaquinaService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;
import io.github.ojoseguilherme.dto.MaquinaResponseDTO;
import io.github.ojoseguilherme.mapper.ClienteMapper;
import io.github.ojoseguilherme.mapper.MaquinaMapper;
import io.github.ojoseguilherme.service.ClienteService;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@Path("/minha-conta")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("CLIENTE")
@ApplicationScoped
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "2. Minha Conta")
public class ClienteEcommerceResource {

    @Inject
    JsonWebToken jwt;

    @Inject
    ClienteRepository clienteRepository;

    @Inject
    EnderecoRepository enderecoRepository;

    @Inject
    ListaDesejoRepository listaDesejoRepository;

    @Inject
    MaquinaService maquinaService;

    @Inject
    ClienteService clienteService;

    private Cliente getClienteLogado() {
        String email = jwt.getClaim("email");
        if (email == null || email.isBlank()) {
            return null;
        }

        String nome = jwt.getClaim("name");
        if (nome == null || nome.isBlank()) {
            nome = jwt.getClaim("preferred_username");
        }

        return clienteService.obterOuCriarCliente(email, nome);
    }

    @GET
    public Response meuPerfil() {
        Cliente cliente = getClienteLogado();
        if (cliente == null) {
            return Response.status(Response.Status.UNAUTHORIZED).build();
        }
        return Response.ok(ClienteMapper.toResponseDTO(cliente)).build();
    }

    // --- ENDERECOS ---

    @GET
    @Path("/enderecos")
    public Response meusEnderecos() {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();
        List<Endereco> enderecos = enderecoRepository.findByCliente(cliente.getId());
        return Response.ok(enderecos).build();
    }

    @POST
    @Path("/enderecos")
    @Transactional
    public Response adicionarEndereco(Endereco endereco) {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        endereco.setCliente(cliente);
        enderecoRepository.persist(endereco);
        return Response.status(Response.Status.CREATED).entity(endereco).build();
    }

    @PUT
    @Path("/enderecos/{id}")
    @Transactional
    public Response atualizarEndereco(@PathParam("id") Long id, Endereco novoEndereco) {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        Endereco enderecoExistente = enderecoRepository.findById(id);
        if (enderecoExistente == null || !enderecoExistente.getCliente().getId().equals(cliente.getId())) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        enderecoExistente.setEndereco(novoEndereco.getEndereco());
        enderecoExistente.setCep(novoEndereco.getCep());
        enderecoExistente.setCidade(novoEndereco.getCidade());
        enderecoExistente.setComplemento(novoEndereco.getComplemento());

        enderecoRepository.persist(enderecoExistente);
        return Response.ok(enderecoExistente).build();
    }

    @DELETE
    @Path("/enderecos/{id}")
    @Transactional
    public Response removerEndereco(@PathParam("id") Long id) {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        Endereco endereco = enderecoRepository.findById(id);
        if (endereco == null || !endereco.getCliente().getId().equals(cliente.getId())) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        enderecoRepository.delete(endereco);
        return Response.noContent().build();
    }

    // --- LISTA DE DESEJOS ---

    @GET
    @Path("/lista-desejos")
    @Transactional
    public Response minhaListaDesejos() {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        ListaDesejo lista = listaDesejoRepository.findByCliente(cliente.getId());
        if (lista == null) {
            return Response.ok(List.of()).build();
        }

        List<MaquinaResponseDTO> dtoList = lista.getMaquinas().stream()
                .map(MaquinaMapper::toResponseDTO)
                .toList();
        return Response.ok(dtoList).build();
    }

    @POST
    @Path("/lista-desejos/{idMaquina}")
    @Transactional
    public Response adicionarDesejo(@PathParam("idMaquina") Long idMaquina) {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        Maquina maquina = maquinaService.findById(idMaquina);
        if (maquina == null)
            return Response.status(Response.Status.NOT_FOUND).build();

        ListaDesejo lista = listaDesejoRepository.findByCliente(cliente.getId());
        if (lista == null) {
            lista = new ListaDesejo();
            lista.setCliente(cliente);
            listaDesejoRepository.persist(lista);
        }

        if (!lista.getMaquinas().contains(maquina)) {
            lista.getMaquinas().add(maquina);
            listaDesejoRepository.persist(lista);
        }

        List<MaquinaResponseDTO> dtoList = lista.getMaquinas().stream()
                .map(MaquinaMapper::toResponseDTO)
                .toList();
        return Response.ok(dtoList).build();
    }

    @DELETE
    @Path("/lista-desejos/{idMaquina}")
    @Transactional
    public Response removerDesejo(@PathParam("idMaquina") Long idMaquina) {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        ListaDesejo lista = listaDesejoRepository.findByCliente(cliente.getId());
        if (lista != null) {
            lista.getMaquinas().removeIf(m -> m.getId().equals(idMaquina));
            listaDesejoRepository.persist(lista);
        }

        return Response.noContent().build();
    }
}
