package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.exception.ValidationException;
import io.github.ojoseguilherme.model.Bateria;
import io.github.ojoseguilherme.repository.BateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class BateriaServiceImpl implements BateriaService {

    @Inject
    BateriaRepository repository;

    @Override
    public List<Bateria> findAll() {
        return repository.findAll().list();
    }

    @Override
    public List<Bateria> findByNome(String nome) {
        return repository.findByNome(nome).list();
    }

    @Override
    public Bateria findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Bateria create(Bateria bateria) {
        if (repository.existsByNomeIgnoreCase(bateria.getNome())) {
            throw new ValidationException("Ja existe uma bateria com o nome '" + bateria.getNome() + "' no sistema.",
                    "nome");
        }

        repository.persist(bateria);
        return bateria;
    }

    @Override
    @Transactional
    public void update(Long id, Bateria bateria) {
        Bateria entity = repository.findById(id);
        if (entity == null) {
            throw new RuntimeException("Bateria não encontrada");
        }

        if (repository.existsByNomeIgnoreCaseAndIdNot(bateria.getNome(), id)) {
            throw new ValidationException("Ja existe uma bateria com o nome '" + bateria.getNome() + "' no sistema.",
                    "nome");
        }

        entity.setNome(bateria.getNome());
        entity.setCapacidadeMAh(bateria.getCapacidadeMAh());
        entity.setVoltagem(bateria.getVoltagem());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}