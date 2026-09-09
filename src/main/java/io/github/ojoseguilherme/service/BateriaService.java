package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.model.Bateria;

public interface BateriaService {

    List<Bateria> findAll();

    List<Bateria> findByNome(String nome);

    Bateria findById(Long id);

    Bateria create(Bateria bateria);

    void update(Long id, Bateria bateria);

    void delete(Long id);
}