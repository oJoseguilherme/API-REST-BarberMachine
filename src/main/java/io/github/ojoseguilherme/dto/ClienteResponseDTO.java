package io.github.ojoseguilherme.dto;

import java.time.LocalDateTime;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String email,
        LocalDateTime dataCadastro) {
}