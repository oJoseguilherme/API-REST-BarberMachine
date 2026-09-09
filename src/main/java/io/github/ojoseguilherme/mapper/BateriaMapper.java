package io.github.ojoseguilherme.mapper;

import io.github.ojoseguilherme.dto.BateriaRequestDTO;
import io.github.ojoseguilherme.dto.BateriaResponseDTO;
import io.github.ojoseguilherme.model.Bateria;

public class BateriaMapper {

    public static Bateria toEntity(BateriaRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Bateria bateria = new Bateria();
        bateria.setNome(dto.nome());
        bateria.setCapacidadeMAh(dto.capacidadeMAh());
        bateria.setVoltagem(dto.voltagem());

        return bateria;
    }

    public static BateriaResponseDTO toResponseDTO(Bateria bateria) {
        if (bateria == null) {
            return null;
        }

        return new BateriaResponseDTO(
                bateria.getId(),
                bateria.getNome(),
                bateria.getCapacidadeMAh(),
                bateria.getVoltagem());
    }
}