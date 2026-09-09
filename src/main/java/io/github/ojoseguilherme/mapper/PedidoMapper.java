package io.github.ojoseguilherme.mapper;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Objects;

import io.github.ojoseguilherme.dto.ItemPedidoRequestDTO;
import io.github.ojoseguilherme.dto.ItemPedidoResponseDTO;
import io.github.ojoseguilherme.dto.PedidoRequestDTO;
import io.github.ojoseguilherme.dto.PedidoResponseDTO;
import io.github.ojoseguilherme.model.Cliente;
import io.github.ojoseguilherme.model.ItemPedido;
import io.github.ojoseguilherme.model.Pedido;

public class PedidoMapper {

    public static Pedido toEntity(PedidoRequestDTO dto, Cliente cliente) {
        if (dto == null || cliente == null) {
            return null;
        }

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setDataPedido(java.time.LocalDateTime.now());
        pedido.setStatus(io.github.ojoseguilherme.model.PedidoStatus.PENDENTE);

        List<ItemPedido> itens = dto.itens().stream()
                .map(PedidoMapper::toItemEntity)
                .toList();

        itens.forEach(pedido::adicionarItem);
        pedido.setTotal(calcularTotal(itens));
        return pedido;
    }

    public static ItemPedido toItemEntity(ItemPedidoRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        ItemPedido item = new ItemPedido();
        item.setTipoProduto(dto.tipoProduto());
        item.setIdProduto(dto.idProduto());
        item.setNomeProduto(dto.nomeProduto());
        item.setQuantidade(dto.quantidade());
        item.setPrecoUnitario(dto.precoUnitario());
        item.setSubtotal(dto.precoUnitario() * dto.quantidade());
        return item;
    }

    public static PedidoResponseDTO toResponseDTO(Pedido pedido) {
        if (pedido == null) {
            return null;
        }

        return new PedidoResponseDTO(
                pedido.getId(),
                pedido.getCliente().getId(),
                pedido.getDataPedido(),
                pedido.getStatus(),
                pedido.getTotal(),
                pedido.getFormaPagamento(),
                pedido.getCodigoPix(),
                toItemResponseDTOs(pedido.getItens()));
    }

    public static ItemPedidoResponseDTO toItemResponseDTO(ItemPedido item) {
        if (item == null) {
            return null;
        }

        return new ItemPedidoResponseDTO(
                item.getId(),
                item.getTipoProduto(),
                item.getIdProduto(),
                item.getNomeProduto(),
                item.getQuantidade(),
                item.getPrecoUnitario(),
                item.getSubtotal());
    }

    public static List<ItemPedidoResponseDTO> toItemResponseDTOs(List<ItemPedido> itens) {
        if (itens == null) {
            return null;
        }
        return itens.stream().map(PedidoMapper::toItemResponseDTO).collect(Collectors.toList());
    }

    public static List<PedidoResponseDTO> toResponseDTOs(List<Pedido> pedidos) {
        if (pedidos == null) {
            return null;
        }
        return pedidos.stream().map(PedidoMapper::toResponseDTO).collect(Collectors.toList());
    }

    private static double calcularTotal(List<ItemPedido> itens) {
        if (itens == null) {
            return 0.0;
        }
        // Sum subtotals, safely handling possible null values
        return itens.stream()
                .filter(Objects::nonNull)
                .mapToDouble(item -> {
                    Double subtotal = item.getSubtotal();
                    return subtotal != null ? subtotal : 0.0;
                })
                .sum();
    }
}
