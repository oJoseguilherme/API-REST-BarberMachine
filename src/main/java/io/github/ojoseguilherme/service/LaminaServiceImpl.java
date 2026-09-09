package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.exception.ValidationException;
import io.github.ojoseguilherme.model.Lamina;
import io.github.ojoseguilherme.model.TipoLamina;
import io.github.ojoseguilherme.model.TipoMaquina;
import io.github.ojoseguilherme.repository.LaminaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class LaminaServiceImpl implements LaminaService {

    @Inject
    LaminaRepository laminaRepository;

    @Override
    public List<Lamina> findAll() {
        return laminaRepository.listAll();
    }

    @Override
    public Lamina findById(Long id) {
        return laminaRepository.findById(id);

    }

    @Override
    public List<Lamina> findByNome(String nome) {
        return laminaRepository.findByNome(nome).list();
    }

    @Override
    public List<Lamina> findByMarca(Long idMarca) {
        return laminaRepository.findByMarca(idMarca).list();
    }

    @Override
    public List<Lamina> findByTipoLamina(Long idTipoLamina) {

        if (idTipoLamina == null) {
            throw new IllegalArgumentException("idTipoLamina nao pode ser nulo");
        }
        TipoLamina tipoLamina = TipoLamina.valueOf(idTipoLamina);
        if (tipoLamina == null) {
            throw new IllegalArgumentException("Tipo de lamina invalido: " + idTipoLamina);
        }

        return laminaRepository.findByTipoLamina(TipoLamina.valueOf(idTipoLamina)).list();
    }

    @Override
    public List<Lamina> findByTipoMaquina(Long idTipoMaquina) {

        if (idTipoMaquina == null) {
            throw new IllegalArgumentException("idTipoMaquina nao pode ser nulo");
        }
        TipoMaquina tipoMaquina = TipoMaquina.valueOf(idTipoMaquina);
        if (tipoMaquina == null) {
            throw new IllegalArgumentException("Tipo de maquina invalido: " + idTipoMaquina);
        }

        return laminaRepository.findByTipoMaquina(TipoMaquina.valueOf(idTipoMaquina)).list();
    }

    @Override
    @Transactional
    public Lamina create(Lamina lamina) {
        if (laminaRepository.existsByAtributos(lamina.getMarca().getId(), lamina.getTipoLamina(), lamina.getTipoMaquina())) {
            throw new ValidationException("Ja existe uma lamina com os mesmos atributos no sistema.", "idMarca");
        }

        laminaRepository.persist(lamina);
        return lamina;

    }

    @Override
    @Transactional
    public void update(Long id, Lamina lamina) {

        Lamina entity = laminaRepository.findById(id);
        if (entity == null) {
            throw new RuntimeException("Lamina não encontrada");
        }

        if (laminaRepository.existsByAtributosAndIdNot(lamina.getMarca().getId(), lamina.getTipoLamina(),
                lamina.getTipoMaquina(), id)) {
            throw new ValidationException("Ja existe uma lamina com os mesmos atributos no sistema.", "idMarca");
        }

        entity.setMarca(lamina.getMarca());
        entity.setTipoLamina(lamina.getTipoLamina());
        entity.setTipoMaquina(lamina.getTipoMaquina());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        laminaRepository.deleteById(id);
    }

}
