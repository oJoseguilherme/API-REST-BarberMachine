package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.model.Cliente;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClienteRepository implements PanacheRepository<Cliente> {

    public PanacheQuery<Cliente> findByNome(String nome) {
        return find("SELECT e FROM Cliente e WHERE UPPER(e.nome) LIKE UPPER(?1)", "%" + nome + "%");
    }

    public Cliente findByEmail(String email) {
        return find("email", email).firstResult();
    }

    public boolean existsByEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return count("email", email) > 0;
    }

    public boolean existsByEmailAndIdNot(String email, Long id) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return count("email = ?1 AND id <> ?2", email, id) > 0;
    }
}