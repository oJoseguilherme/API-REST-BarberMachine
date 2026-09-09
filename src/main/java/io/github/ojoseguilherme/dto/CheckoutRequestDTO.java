package io.github.ojoseguilherme.dto;

import java.util.List;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Schema(description = "DTO de solicitação de checkout")
public record CheckoutRequestDTO(
        @Schema(examples = {"1"}, description = "ID do endereço de entrega")
        Long idEnderecoEntrega,
        
        io.github.ojoseguilherme.model.FormaPagamento formaPagamento,
        
        List<ItemCheckoutDTO> itens
) {}


