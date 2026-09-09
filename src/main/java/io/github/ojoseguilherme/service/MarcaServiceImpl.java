package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.exception.ValidationException;
import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.repository.MarcaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MarcaServiceImpl implements MarcaService {

    @Inject
    MarcaRepository repository;

    @Override
    public List<Marca> findAll() {
        return repository.findAll().list();
    }

    @Override
    public Marca findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Marca> findByNome(String nome) {
        return repository.findByNome(nome).list();
    }

    @Override
    @Transactional
    public Marca create(Marca marca) {
        if (repository.existsByNomeIgnoreCase(marca.getNome())) {
            throw new ValidationException("Ja existe uma marca com o nome '" + marca.getNome() + "' no sistema.", "nome");
        }

        repository.persist(marca);
        return marca;
    }

    @Override
    @Transactional
    public void update(Long id, Marca marca) {
        Marca m = findById(id);

        if (repository.existsByNomeIgnoreCaseAndIdNot(marca.getNome(), id)) {
            throw new ValidationException("Ja existe uma marca com o nome '" + marca.getNome() + "' no sistema.", "nome");
        }

        m.setNome(marca.getNome());
        m.setPaisOrigem(marca.getPaisOrigem());

    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);

    }

}
