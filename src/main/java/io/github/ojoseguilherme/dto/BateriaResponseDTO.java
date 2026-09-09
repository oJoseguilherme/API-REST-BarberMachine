package io.github.ojoseguilherme.dto;

public record BateriaResponseDTO(
        Long id,
        String nome,
        Double capacidadeMAh,
        Double voltagem) {
}