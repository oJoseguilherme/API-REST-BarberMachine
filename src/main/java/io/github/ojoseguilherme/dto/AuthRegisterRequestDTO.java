package io.github.ojoseguilherme.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO para requisição de cadastro de usuário cliente.
 */
public record AuthRegisterRequestDTO(
        @NotBlank(message = "O login é obrigatório") String login,
        @NotBlank(message = "A senha é obrigatória") String senha,
        @NotBlank(message = "O nome é obrigatório") String nome,
        String email) {
}
