package io.github.ojoseguilherme.mapper;

import io.github.ojoseguilherme.dto.LaminaRequestDTO;
import io.github.ojoseguilherme.dto.LaminaResponseDTO;
import io.github.ojoseguilherme.model.Lamina;
import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.model.TipoLamina;
import io.github.ojoseguilherme.model.TipoMaquina;

public class LaminaMapper {
    public static Lamina toEntity(LaminaRequestDTO dto) {

        if (dto == null)
            return null;

        Lamina lamina = new Lamina();
        Marca marca = new Marca();

        marca.setId(dto.idMarca());
        lamina.setMarca(marca);
        lamina.setTipoLamina(TipoLamina.valueOf(dto.idTipoLamina()));
        lamina.setTipoMaquina(TipoMaquina.valueOf(dto.idTipoMaquina()));

        return lamina;

    }

    public static LaminaResponseDTO toResponseDTO(Lamina lamina) {
        if (lamina == null)
            return null;

        Marca marca = lamina.getMarca();
        TipoLamina tipoLamina = lamina.getTipoLamina();
        TipoMaquina tipoMaquina = lamina.getTipoMaquina();

        return new LaminaResponseDTO(

                lamina.getId(),
                marca != null ? marca.getId() : null,
                marca != null ? marca.getNome() : null,
                tipoLamina != null ? tipoLamina.getID() : null,
                tipoLamina != null ? tipoLamina.getNOME() : null,
                tipoMaquina != null ? tipoMaquina.getId() : null,
                tipoMaquina != null ? tipoMaquina.getNome() : null

        );

    }

}
