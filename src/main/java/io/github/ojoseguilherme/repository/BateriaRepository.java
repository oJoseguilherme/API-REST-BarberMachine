package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.model.Bateria;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BateriaRepository implements PanacheRepository<Bateria> {

    public PanacheQuery<Bateria> findByNome(String nome) {
        return find("SELECT b FROM Bateria b WHERE UPPER(b.nome) LIKE UPPER(?1)", "%" + nome + "%");
    }

    public boolean existsByNomeIgnoreCase(String nome) {
        return count("UPPER(nome) = UPPER(?1)", nome) > 0;
    }

    public boolean existsByNomeIgnoreCaseAndIdNot(String nome, Long id) {
        return count("UPPER(nome) = UPPER(?1) AND id <> ?2", nome, id) > 0;
    }
}