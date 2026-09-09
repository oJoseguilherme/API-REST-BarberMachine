package io.github.ojoseguilherme.dto;

import java.util.List;

public record MaquinaResponseDTO(
                Long id,
                String nome,
                Long idMarca,
                String nomeMarca,
                Long idCorpoMaquina,
                List<Long> idsLaminas,
                Long idCarregador,
                Long idTipoMaquina,
                String nomeTipoMaquina,
                Double precoCusto,
                Double preco,
                Integer estoque) {
}