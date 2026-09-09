package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.model.ListaDesejo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ListaDesejoRepository implements PanacheRepository<ListaDesejo> {
    public ListaDesejo findByCliente(Long clienteId) {
        return find("cliente.id", clienteId).firstResult();
    }
}
