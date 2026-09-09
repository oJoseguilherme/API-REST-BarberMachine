package io.github.ojoseguilherme.dto;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record PedidoRequestDTO(
        @NotNull(message = "O id do cliente é obrigatório") Long idCliente,
        @NotEmpty(message = "A lista de itens do pedido não pode ser vazia") List<ItemPedidoRequestDTO> itens) {
}
