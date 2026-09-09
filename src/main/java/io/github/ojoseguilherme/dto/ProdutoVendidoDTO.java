package io.github.ojoseguilherme.dto;

public record ProdutoVendidoDTO(
    Long maquinaId,
    String nomeMaquina,
    Long totalVendido
) {}
