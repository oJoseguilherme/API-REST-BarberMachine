package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.NotNull;

public record LaminaRequestDTO(
        @NotNull(message = "O id da marca é obrigatório") Long idMarca,
        @NotNull(message = "O id do tipo de lâmina é obrigatório") Long idTipoLamina,
        @NotNull(message = "O id do tipo de máquina é obrigatório") Long idTipoMaquina) {

}
