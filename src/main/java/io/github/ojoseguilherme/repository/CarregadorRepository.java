package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.model.Carregador;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CarregadorRepository implements PanacheRepository<Carregador> {

    public PanacheQuery<Carregador> findByMarca(Long idMarca) {
        return find("SELECT c FROM Carregador c WHERE c.marca.id = ?1", idMarca);
    }

    public boolean existsByAtributos(Long idMarca, Double potenciaWatts, Double comprimentoCabo) {
        return count("marca.id = ?1 AND potenciaWatts = ?2 AND comprimentoCabo = ?3", idMarca, potenciaWatts,
                comprimentoCabo) > 0;
    }

    public boolean existsByAtributosAndIdNot(Long idMarca, Double potenciaWatts, Double comprimentoCabo, Long id) {
        return count("marca.id = ?1 AND potenciaWatts = ?2 AND comprimentoCabo = ?3 AND id <> ?4", idMarca,
                potenciaWatts, comprimentoCabo, id) > 0;
    }
}