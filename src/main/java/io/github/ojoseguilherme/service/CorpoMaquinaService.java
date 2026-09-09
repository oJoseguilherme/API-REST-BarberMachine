package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.model.CorpoMaquina;

public interface CorpoMaquinaService {

    List<CorpoMaquina> findAll();

    List<CorpoMaquina> findByBateria(Long idBateria);

    CorpoMaquina findById(Long id);

    CorpoMaquina create(CorpoMaquina corpoMaquina);

    void update(Long id, CorpoMaquina corpoMaquina);

    void delete(Long id);
}