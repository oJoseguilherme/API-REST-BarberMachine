package io.github.ojoseguilherme.mapper;

import io.github.ojoseguilherme.dto.CorpoMaquinaRequestDTO;
import io.github.ojoseguilherme.dto.CorpoMaquinaResponseDTO;
import io.github.ojoseguilherme.model.Bateria;
import io.github.ojoseguilherme.model.CorpoMaquina;

public class CorpoMaquinaMapper {

    public static CorpoMaquina toEntity(CorpoMaquinaRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        CorpoMaquina corpoMaquina = new CorpoMaquina();
        Bateria bateria = new Bateria();

        bateria.setId(dto.idBateria());
        corpoMaquina.setBateria(bateria);
        corpoMaquina.setPeso(dto.peso());
        corpoMaquina.setPotenciaMotor(dto.potenciaMotor());

        return corpoMaquina;
    }

    public static CorpoMaquinaResponseDTO toResponseDTO(CorpoMaquina corpoMaquina) {
        if (corpoMaquina == null) {
            return null;
        }

        return new CorpoMaquinaResponseDTO(
                corpoMaquina.getId(),
                corpoMaquina.getBateria() != null ? corpoMaquina.getBateria().getId() : null,
                corpoMaquina.getPeso(),
                corpoMaquina.getPotenciaMotor());
    }
}