package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.model.Endereco;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class EnderecoRepository implements PanacheRepository<Endereco> {
    public List<Endereco> findByCliente(Long clienteId) {
        return list("cliente.id", clienteId);
    }
}
