package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record BateriaRequestDTO(
        @NotBlank(message = "O nome da bateria é obrigatório") String nome,
        @Positive(message = "A capacidade em mAh deve ser maior que zero") Double capacidadeMAh,
        @Positive(message = "A voltagem deve ser maior que zero") Double voltagem) {
}