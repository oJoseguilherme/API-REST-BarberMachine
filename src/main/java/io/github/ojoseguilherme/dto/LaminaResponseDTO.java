package io.github.ojoseguilherme.dto;

public record LaminaResponseDTO(
        Long id,
        Long idMarca,
        String nomeMarca,
        Long idTipoLamina,
        String nomeTipoLamina,
        Long idTipoMaquina,
        String nomeTipoMaquina) {

}
