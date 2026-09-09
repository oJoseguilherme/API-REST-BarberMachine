package io.github.ojoseguilherme.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.mindrot.jbcrypt.BCrypt;

import jakarta.enterprise.context.ApplicationScoped;

/**
 * Serviço de hash e verificação de senhas
 * Utiliza BCrypt para armazenamento seguro de senhas
 * Utiliza SHA-256 para outros casos de uso
 */
@ApplicationScoped
public class HashService {

    /**
     * Gera hash BCrypt para uma senha em texto plano
     * BCrypt utiliza salt aleatório, tornando-o seguro mesmo se a mesma senha for
     * usada
     * 
     * @param senha a senha em texto plano
     * @return o hash BCrypt da senha
     */
    public String bcrypt(String senha) {
        return BCrypt.hashpw(senha, BCrypt.gensalt());
    }

    /**
     * Verifica se uma senha em texto plano corresponde ao hash BCrypt armazenado
     * 
     * @param senha a senha em texto plano para verificação
     * @param hash  o hash BCrypt armazenado no banco de dados
     * @return true se a senha corresponde ao hash, false caso contrário
     */
    public boolean verificarBcrypt(String senha, String hash) {
        return BCrypt.checkpw(senha, hash);
    }

    /**
     * Gera um hash SHA-256 para um valor
     * Útil para hashing de dados que não sejam senhas
     * 
     * @param valor o valor a ser hashado
     * @return o hash SHA-256 em hexadecimal
     */
    public String sha256(String valor) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(valor.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder(hashBytes.length * 2);
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Erro ao gerar hash SHA-256", e);
        }
    }
}
