package io.github.ojoseguilherme.dto;

/**
 * DTO para resposta de autenticação (login)
 * Contém o token JWT e seu tipo
 */
public record AuthResponseDTO(
        String token,
        String tipo) {
}
