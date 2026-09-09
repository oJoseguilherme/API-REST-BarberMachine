package io.github.ojoseguilherme.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MaquinaRequestDTO(
                @NotBlank(message = "O nome da máquina é obrigatório") String nome,
                @NotNull(message = "O id da marca é obrigatório") Long idMarca,
                @NotNull(message = "O id do corpo da máquina é obrigatório") Long idCorpoMaquina,
                @NotNull(message = "Os ids das lâminas são obrigatórios") List<Long> idsLaminas,
                @NotNull(message = "O id do carregador é obrigatório") Long idCarregador,
                @NotNull(message = "O id do tipo de máquina é obrigatório") Long idTipoMaquina,
                Double precoCusto,
                Double preco,
                Integer estoque) {
}