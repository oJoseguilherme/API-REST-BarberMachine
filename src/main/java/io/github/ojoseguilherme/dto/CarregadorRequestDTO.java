package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CarregadorRequestDTO(
                @NotNull(message = "O id da marca é obrigatório") Long idMarca,
                @NotNull(message = "A potência em watts é obrigatória") @Positive(message = "A potência em watts deve ser maior que zero") Double potenciaWatts,
                @NotNull(message = "O comprimento do cabo é obrigatório") @DecimalMin(value = "0.0", inclusive = false, message = "O comprimento do cabo deve ser maior que zero") Double comprimentoCabo) {
}