package io.github.ojoseguilherme.resource;

import io.github.ojoseguilherme.dto.CheckoutRequestDTO;
import io.github.ojoseguilherme.mapper.PedidoMapper;
import io.github.ojoseguilherme.model.Cliente;
import io.github.ojoseguilherme.model.Pedido;
import io.github.ojoseguilherme.repository.ClienteRepository;
import io.github.ojoseguilherme.repository.PedidoRepository;
import io.github.ojoseguilherme.service.CheckoutService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;

@Path("/meus-pedidos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("CLIENTE")
@org.eclipse.microprofile.openapi.annotations.tags.Tag(name = "3. Meus Pedidos")
public class PedidoEcommerceResource {

    @Inject
    JsonWebToken jwt;

    @Inject
    ClienteRepository clienteRepository;

    @Inject
    PedidoRepository pedidoRepository;

    @Inject
    CheckoutService checkoutService;

    @Inject
    io.github.ojoseguilherme.service.ClienteService clienteService;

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
    public Response meusPedidos() {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        List<Pedido> pedidos = pedidoRepository.find("cliente.id", cliente.getId()).list();
        return Response.ok(PedidoMapper.toResponseDTOs(pedidos)).build();
    }

    @GET
    @Path("/{id}")
    public Response meuPedidoDetalhe(@PathParam("id") Long id) {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        Pedido pedido = pedidoRepository.findById(id);
        if (pedido == null || !pedido.getCliente().getId().equals(cliente.getId())) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(PedidoMapper.toResponseDTO(pedido)).build();
    }

    @POST
    @Path("/checkout")
    public Response checkout(CheckoutRequestDTO dto) {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        try {
            Pedido pedido = checkoutService.finalizarCompra(cliente, dto);
            return Response.status(Response.Status.CREATED).entity(PedidoMapper.toResponseDTO(pedido)).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        } catch (IllegalStateException e) {
            return Response.status(Response.Status.CONFLICT).entity(e.getMessage()).build();
        }
    }

    @PATCH
    @Path("/{id}/pagar")
    @jakarta.transaction.Transactional
    public Response simularPagamento(@PathParam("id") Long id) {
        Cliente cliente = getClienteLogado();
        if (cliente == null)
            return Response.status(Response.Status.UNAUTHORIZED).build();

        Pedido pedido = pedidoRepository.findById(id);
        if (pedido == null || !pedido.getCliente().getId().equals(cliente.getId())) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        if (pedido.getStatus() == io.github.ojoseguilherme.model.PedidoStatus.PENDENTE) {
            pedido.setStatus(io.github.ojoseguilherme.model.PedidoStatus.PAGO);
            pedidoRepository.persist(pedido);
            return Response.ok(PedidoMapper.toResponseDTO(pedido)).build();
        }

        return Response.status(Response.Status.BAD_REQUEST).entity("Pedido não está pendente de pagamento.").build();
    }
}
