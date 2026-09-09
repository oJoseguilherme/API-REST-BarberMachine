package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.model.Cliente;

public interface ClienteService {

    List<Cliente> findAll();

    Cliente findById(Long id);

    List<Cliente> findByNome(String nome);

    Cliente create(Cliente cliente);

    Cliente obterOuCriarCliente(String email, String nomeCompleto);

    void update(Long id, Cliente cliente);

    void delete(Long id);
}