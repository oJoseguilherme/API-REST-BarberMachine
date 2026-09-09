package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ItemPedidoRequestDTO(
        @NotBlank(message = "O tipo do produto é obrigatório") String tipoProduto,
        @NotNull(message = "O id do produto é obrigatório") Long idProduto,
        @NotBlank(message = "O nome do produto é obrigatório") String nomeProduto,
        @NotNull(message = "A quantidade é obrigatória") @Min(value = 1, message = "A quantidade deve ser no mínimo 1") Integer quantidade,
        @NotNull(message = "O preço unitário é obrigatório") @Min(value = 1, message = "O preço unitário deve ser maior que zero") Double precoUnitario) {
}
