package io.github.ojoseguilherme.mapper;

import io.github.ojoseguilherme.dto.MarcaRequestDTO;
import io.github.ojoseguilherme.dto.MarcaResponseDTO;
import io.github.ojoseguilherme.model.Marca;

public class MarcaMapper {

public static Marca toEntity( MarcaRequestDTO dto){
    if (dto == null) 
        return null;
    Marca marca = new Marca();
    marca.setNome(dto.nome());
    marca.setPaisOrigem(dto.paisOrigem());
    
    return marca;

}

    public static MarcaResponseDTO toResponseDTO(Marca marca){
       if (marca == null) 
        return null;
    
    return new MarcaResponseDTO(
        marca.getId(),
        marca.getNome(),
        marca.getPaisOrigem()
    );
    }
}
