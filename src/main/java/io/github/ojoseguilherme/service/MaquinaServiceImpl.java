package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.exception.ValidationException;
import io.github.ojoseguilherme.model.Maquina;
import io.github.ojoseguilherme.model.TipoMaquina;
import io.github.ojoseguilherme.repository.MaquinaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MaquinaServiceImpl implements MaquinaService {

    @Inject
    MaquinaRepository repository;

    @Override
    public List<Maquina> findAll() {
        return repository.findAll().list();
    }

    @Override
    public Maquina findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Maquina> findByNome(String nome) {
        return repository.findByNome(nome).list();
    }

    @Override
    public List<Maquina> findByMarca(Long idMarca) {
        return repository.findByMarca(idMarca).list();
    }

    @Override
    public List<Maquina> findByTipoMaquina(Long idTipoMaquina) {
        if (idTipoMaquina == null) {
            throw new IllegalArgumentException("idTipoMaquina nao pode ser nulo");
        }

        TipoMaquina tipoMaquina = TipoMaquina.valueOf(idTipoMaquina);
        if (tipoMaquina == null) {
            throw new IllegalArgumentException("Tipo de maquina invalido: " + idTipoMaquina);
        }

        return repository.findByTipoMaquina(tipoMaquina).list();
    }

    @Override
    public List<Maquina> findByFiltro(String nome, String nomeMarca, String nomeTipoMaquina) {
        TipoMaquina tipoMaquina = null;
        if (nomeTipoMaquina != null && !nomeTipoMaquina.trim().isEmpty()) {
            for (TipoMaquina t : TipoMaquina.values()) {
                if (t.getNome().equalsIgnoreCase(nomeTipoMaquina) || t.name().equalsIgnoreCase(nomeTipoMaquina)) {
                    tipoMaquina = t;
                    break;
                }
            }
        }
        return repository.findByFiltro(nome, nomeMarca, tipoMaquina).list();
    }

    @Override
    @Transactional
    public Maquina create(Maquina maquina) {
        if (repository.existsByNomeIgnoreCase(maquina.getNome())) {
            throw new ValidationException("Ja existe uma maquina com o nome '" + maquina.getNome() + "' no sistema.",
                    "nome");
        }

        repository.persist(maquina);
        return maquina;
    }

    @Override
    @Transactional
    public void update(Long id, Maquina maquina) {
        Maquina entity = repository.findById(id);
        if (entity == null) {
            throw new RuntimeException("Maquina não encontrada");
        }

        if (repository.existsByNomeIgnoreCaseAndIdNot(maquina.getNome(), id)) {
            throw new ValidationException("Ja existe uma maquina com o nome '" + maquina.getNome() + "' no sistema.",
                    "nome");
        }

        entity.setNome(maquina.getNome());
        entity.setMarca(maquina.getMarca());
        entity.setCorpoMaquina(maquina.getCorpoMaquina());
        entity.setLaminas(maquina.getLaminas());
        entity.setCarregador(maquina.getCarregador());
        entity.setTipoMaquina(maquina.getTipoMaquina());
        entity.setPrecoCusto(maquina.getPrecoCusto());
        entity.setPreco(maquina.getPreco());
        entity.setEstoque(maquina.getEstoque());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}