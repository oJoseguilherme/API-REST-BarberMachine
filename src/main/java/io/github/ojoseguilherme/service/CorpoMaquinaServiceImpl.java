package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.exception.ValidationException;
import io.github.ojoseguilherme.model.CorpoMaquina;
import io.github.ojoseguilherme.repository.CorpoMaquinaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CorpoMaquinaServiceImpl implements CorpoMaquinaService {

    @Inject
    CorpoMaquinaRepository repository;

    @Override
    public List<CorpoMaquina> findAll() {
        return repository.findAll().list();
    }

    @Override
    public List<CorpoMaquina> findByBateria(Long idBateria) {
        return repository.findByBateria(idBateria).list();
    }

    @Override
    public CorpoMaquina findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public CorpoMaquina create(CorpoMaquina corpoMaquina) {
        if (repository.existsByBateriaId(corpoMaquina.getBateria().getId())) {
            throw new ValidationException(
                    "Ja existe um corpo de maquina vinculado a bateria de id '" + corpoMaquina.getBateria().getId()
                            + "' no sistema.",
                    "idBateria");
        }

        repository.persist(corpoMaquina);
        return corpoMaquina;
    }

    @Override
    @Transactional
    public void update(Long id, CorpoMaquina corpoMaquina) {
        CorpoMaquina entity = repository.findById(id);
        if (entity == null) {
            throw new RuntimeException("CorpoMaquina não encontrado");
        }

        if (repository.existsByBateriaIdAndIdNot(corpoMaquina.getBateria().getId(), id)) {
            throw new ValidationException(
                    "Ja existe um corpo de maquina vinculado a bateria de id '" + corpoMaquina.getBateria().getId()
                            + "' no sistema.",
                    "idBateria");
        }

        entity.setBateria(corpoMaquina.getBateria());
        entity.setPeso(corpoMaquina.getPeso());
        entity.setPotenciaMotor(corpoMaquina.getPotenciaMotor());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}