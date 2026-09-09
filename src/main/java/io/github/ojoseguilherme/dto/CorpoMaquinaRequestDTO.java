package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CorpoMaquinaRequestDTO(
                @NotNull(message = "O id da bateria é obrigatório") Long idBateria,
                @NotNull(message = "O peso é obrigatório") @Positive(message = "O peso deve ser maior que zero") Double peso,
                @NotNull(message = "A potência do motor é obrigatória") @Positive(message = "A potência do motor deve ser maior que zero") Double potenciaMotor) {
}