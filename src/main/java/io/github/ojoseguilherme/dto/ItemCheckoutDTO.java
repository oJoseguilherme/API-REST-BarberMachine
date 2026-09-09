package io.github.ojoseguilherme.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

public record ItemCheckoutDTO(
        @Schema(examples = {"1"}, description = "ID da máquina do catálogo")
        Long idMaquina,
        
        @Schema(examples = {"1"}, description = "Quantidade de itens")
        Integer quantidade
) {}
