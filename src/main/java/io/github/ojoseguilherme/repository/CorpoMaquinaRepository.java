package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.model.CorpoMaquina;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CorpoMaquinaRepository implements PanacheRepository<CorpoMaquina> {

    public PanacheQuery<CorpoMaquina> findByBateria(Long idBateria) {
        return find("SELECT c FROM CorpoMaquina c WHERE c.bateria.id = ?1", idBateria);
    }

    public boolean existsByBateriaId(Long idBateria) {
        return count("bateria.id = ?1", idBateria) > 0;
    }

    public boolean existsByBateriaIdAndIdNot(Long idBateria, Long id) {
        return count("bateria.id = ?1 AND id <> ?2", idBateria, id) > 0;
    }
}