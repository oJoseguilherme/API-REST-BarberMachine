package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.NotBlank;

public record MarcaRequestDTO( 
    @NotBlank(message = "O nome da marca é obrigatório")
    String nome, 
    
    @NotBlank(message = "O país de origem da marca é obrigatório")
    String paisOrigem) {

}
