package io.github.ojoseguilherme.mapper;

import io.github.ojoseguilherme.dto.ClienteRequestDTO;
import io.github.ojoseguilherme.dto.ClienteResponseDTO;
import io.github.ojoseguilherme.model.Cliente;

public class ClienteMapper {

    public static Cliente toEntity(ClienteRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Cliente cliente = new Cliente();
        cliente.setNome(dto.nome());
        cliente.setEmail(dto.email());
        return cliente;
    }

    public static ClienteResponseDTO toResponseDTO(Cliente cliente) {
        if (cliente == null) {
            return null;
        }

        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getDataCadastro());
    }
}