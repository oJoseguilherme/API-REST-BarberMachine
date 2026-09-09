package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.exception.ValidationException;
import io.github.ojoseguilherme.model.Carregador;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CarregadorServiceImpl implements CarregadorService {

    @Inject
    io.github.ojoseguilherme.repository.CarregadorRepository repository;

    @Override
    public List<Carregador> findAll() {
        return repository.findAll().list();
    }

    @Override
    public List<Carregador> findByMarca(Long idMarca) {
        return repository.findByMarca(idMarca).list();
    }

    @Override
    public Carregador findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Carregador create(Carregador carregador) {
        if (repository.existsByAtributos(carregador.getMarca().getId(), carregador.getPotenciaWatts(),
                carregador.getComprimentoCabo())) {
            throw new ValidationException("Ja existe um carregador com os mesmos atributos no sistema.", "idMarca");
        }

        repository.persist(carregador);
        return carregador;
    }

    @Override
    @Transactional
    public void update(Long id, Carregador carregador) {
        Carregador entity = repository.findById(id);
        if (entity == null) {
            throw new RuntimeException("Carregador não encontrado");
        }

        if (repository.existsByAtributosAndIdNot(carregador.getMarca().getId(), carregador.getPotenciaWatts(),
                carregador.getComprimentoCabo(), id)) {
            throw new ValidationException("Ja existe um carregador com os mesmos atributos no sistema.", "idMarca");
        }

        entity.setPotenciaWatts(carregador.getPotenciaWatts());
        entity.setComprimentoCabo(carregador.getComprimentoCabo());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}