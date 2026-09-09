package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.model.Maquina;

public interface MaquinaService {

    List<Maquina> findAll();

    Maquina findById(Long id);

    List<Maquina> findByNome(String nome);

    List<Maquina> findByMarca(Long idMarca);

    List<Maquina> findByTipoMaquina(Long idTipoMaquina);

    List<Maquina> findByFiltro(String nome, String nomeMarca, String nomeTipoMaquina);

    Maquina create(Maquina maquina);

    void update(Long id, Maquina maquina);

    void delete(Long id);
}