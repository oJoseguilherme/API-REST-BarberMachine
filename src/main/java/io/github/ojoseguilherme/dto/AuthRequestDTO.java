package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO para requisição de autenticação (login)
 * Contém as credenciais do usuário
 */
public record AuthRequestDTO(
        @NotBlank(message = "O login é obrigatório") String login,

        @NotBlank(message = "A senha é obrigatória") String senha) {
}
