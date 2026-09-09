package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequestDTO(
        @NotBlank(message = "O nome do cliente é obrigatório") String nome,

        String email) {
}