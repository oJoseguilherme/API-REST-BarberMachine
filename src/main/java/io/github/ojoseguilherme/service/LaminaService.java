package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.model.Lamina;

public interface LaminaService {

    List<Lamina> findAll();

    Lamina findById(Long id);

    List<Lamina> findByNome(String nome);

    List<Lamina> findByMarca(Long idMarca);

    List<Lamina> findByTipoLamina(Long idTipoLamina);

    List<Lamina> findByTipoMaquina(Long idTipoMaquina);

    Lamina create(Lamina lamina);

    void update(Long id, Lamina lamina);

    void delete(Long id);

}
