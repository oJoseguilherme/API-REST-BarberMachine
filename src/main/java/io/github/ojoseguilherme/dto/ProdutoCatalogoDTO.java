package io.github.ojoseguilherme.dto;

public record ProdutoCatalogoDTO(
        Long id,
        String nome,
        String marca,
        String tipoMaquina,
        Double preco,
        Integer estoque
) {}
