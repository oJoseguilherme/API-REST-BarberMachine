package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.model.Carregador;

public interface CarregadorService {

    List<Carregador> findAll();

    List<Carregador> findByMarca(Long idMarca);

    Carregador findById(Long id);

    Carregador create(Carregador carregador);

    void update(Long id, Carregador carregador);

    void delete(Long id);
}