package io.github.ojoseguilherme.dto;

import java.time.LocalDateTime;
import java.util.List;

import io.github.ojoseguilherme.model.PedidoStatus;

public record PedidoResponseDTO(
        Long id,
        Long idCliente,
        LocalDateTime dataPedido,
        PedidoStatus status,
        Double total,
        io.github.ojoseguilherme.model.FormaPagamento formaPagamento,
        String codigoPix,
        List<ItemPedidoResponseDTO> itens) {
}
