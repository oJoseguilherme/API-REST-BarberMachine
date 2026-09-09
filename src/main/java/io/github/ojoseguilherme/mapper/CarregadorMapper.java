package io.github.ojoseguilherme.mapper;

import io.github.ojoseguilherme.dto.CarregadorRequestDTO;
import io.github.ojoseguilherme.dto.CarregadorResponseDTO;
import io.github.ojoseguilherme.model.Carregador;
import io.github.ojoseguilherme.model.CarregadorBase;
import io.github.ojoseguilherme.model.Marca;

public class CarregadorMapper {

    public static Carregador toEntity(CarregadorRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        CarregadorBase carregador = new CarregadorBase();
        Marca marca = new Marca();

        marca.setId(dto.idMarca());
        carregador.setMarca(marca);
        carregador.setPotenciaWatts(dto.potenciaWatts());
        carregador.setComprimentoCabo(dto.comprimentoCabo());

        return carregador;
    }

    public static CarregadorResponseDTO toResponseDTO(Carregador carregador) {
        if (carregador == null) {
            return null;
        }

        return new CarregadorResponseDTO(
                carregador.getId(),
                carregador.getMarca() != null ? carregador.getMarca().getId() : null,
                carregador.getMarca() != null ? carregador.getMarca().getNome() : null,
                carregador.getPotenciaWatts(),
                carregador.getComprimentoCabo());
    }
}