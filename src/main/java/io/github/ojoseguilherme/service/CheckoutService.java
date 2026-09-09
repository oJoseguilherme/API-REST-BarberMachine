package io.github.ojoseguilherme.service;

import io.github.ojoseguilherme.dto.CheckoutRequestDTO;
import io.github.ojoseguilherme.model.*;
import io.github.ojoseguilherme.repository.EnderecoRepository;
import io.github.ojoseguilherme.repository.MaquinaRepository;
import io.github.ojoseguilherme.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;

@ApplicationScoped
public class CheckoutService {

    @Inject
    PedidoRepository pedidoRepository;

    @Inject
    MaquinaRepository maquinaRepository;

    @Inject
    EnderecoRepository enderecoRepository;

    @Transactional
    public Pedido finalizarCompra(Cliente cliente, CheckoutRequestDTO dto) {
        Endereco endereco = enderecoRepository.findById(dto.idEnderecoEntrega());
        if (endereco == null || !endereco.getCliente().getId().equals(cliente.getId())) {
            throw new IllegalArgumentException("Endereço inválido ou não pertence ao cliente");
        }

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setEnderecoEntrega(endereco);
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setStatus(PedidoStatus.PENDENTE);
        pedido.setFormaPagamento(dto.formaPagamento());
        if (dto.formaPagamento() == FormaPagamento.PIX) {
            pedido.setCodigoPix(java.util.UUID.randomUUID().toString());
        }
        
        Double total = 0.0;

        for (var itemDto : dto.itens()) {
            Maquina maquina = maquinaRepository.findById(itemDto.idMaquina());
            if (maquina == null) {
                throw new IllegalArgumentException("Máquina não encontrada: " + itemDto.idMaquina());
            }

            if (maquina.getEstoque() < itemDto.quantidade()) {
                throw new IllegalStateException("Estoque insuficiente para a máquina: " + maquina.getNome());
            }

            // Baixa no estoque
            maquina.setEstoque(maquina.getEstoque() - itemDto.quantidade());
            maquinaRepository.persist(maquina);

            ItemPedido item = new ItemPedido();
            item.setIdProduto(maquina.getId());
            item.setNomeProduto(maquina.getNome());
            item.setQuantidade(itemDto.quantidade());
            item.setPrecoUnitario(maquina.getPreco());
            item.setSubtotal(maquina.getPreco() * itemDto.quantidade());

            pedido.adicionarItem(item);
            total += item.getSubtotal();
        }

        if (total > 1500.0) {
            total = total * 0.90; // Aplica 10% de desconto
        }

        pedido.setTotal(total);
        pedidoRepository.persist(pedido);

        return pedido;
    }
}
