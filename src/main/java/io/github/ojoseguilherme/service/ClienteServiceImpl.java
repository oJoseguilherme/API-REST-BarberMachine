package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.exception.ValidationException;
import io.github.ojoseguilherme.model.Cliente;
import io.github.ojoseguilherme.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ClienteServiceImpl implements ClienteService {

    @Inject
    ClienteRepository repository;

    @Override
    public List<Cliente> findAll() {
        return repository.findAll().list();
    }

    @Override
    public Cliente findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Cliente> findByNome(String nome) {
        return repository.findByNome(nome).list();
    }

    @Override
    @Transactional
    public Cliente create(Cliente cliente) {
        if (cliente.getEmail() != null && !cliente.getEmail().isBlank()
                && repository.existsByEmail(cliente.getEmail())) {
            throw new ValidationException("Ja existe um cliente com o email '" + cliente.getEmail() + "' no sistema.",
                    "email");
        }

        repository.persist(cliente);
        return cliente;
    }

    @Override
    @Transactional
    public void update(Long id, Cliente cliente) {
        Cliente existente = findById(id);

        if (cliente.getEmail() != null && !cliente.getEmail().isBlank()
                && repository.existsByEmailAndIdNot(cliente.getEmail(), id)) {
            throw new ValidationException("Ja existe um cliente com o email '" + cliente.getEmail() + "' no sistema.",
                    "email");
        }

        existente.setNome(cliente.getNome());
        existente.setEmail(cliente.getEmail());
    }

    @Override
    @Transactional
    public Cliente obterOuCriarCliente(String email, String nomeCompleto) {
        Cliente existente = repository.findByEmail(email);
        if (existente != null) {
            return existente;
        }

        Cliente novo = new Cliente();
        novo.setEmail(email);
        novo.setNome(nomeCompleto != null && !nomeCompleto.isBlank() ? nomeCompleto : email.split("@")[0]);

        repository.persist(novo);
        return novo;
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}