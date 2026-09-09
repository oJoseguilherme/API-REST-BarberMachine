package io.github.ojoseguilherme.dto;

public record CarregadorResponseDTO(
                Long id,
                Long idMarca,
                String nomeMarca,
                Double potenciaWatts,
                Double comprimentoCabo) {
}