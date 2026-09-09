package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.model.Maquina;
import io.github.ojoseguilherme.model.TipoMaquina;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MaquinaRepository implements PanacheRepository<Maquina> {

    public PanacheQuery<Maquina> findByNome(String nome) {
        return find("UPPER(nome) LIKE UPPER(?1)", "%" + nome + "%");
    }

    public PanacheQuery<Maquina> findByMarca(Long idMarca) {
        return find("marca.id", idMarca);
    }

    public PanacheQuery<Maquina> findByTipoMaquina(TipoMaquina tipoMaquina) {
        return find("tipoMaquina", tipoMaquina);
    }

    public boolean existsByNomeIgnoreCase(String nome) {
        return count("UPPER(nome) = UPPER(?1)", nome) > 0;
    }

    public boolean existsByNomeIgnoreCaseAndIdNot(String nome, Long id) {
        return count("UPPER(nome) = UPPER(?1) AND id <> ?2", nome, id) > 0;
    }

    public PanacheQuery<Maquina> findByFiltro(String nome, String nomeMarca, TipoMaquina tipoMaquina) {
        StringBuilder query = new StringBuilder("1=1");
        java.util.Map<String, Object> params = new java.util.HashMap<>();

        if (nome != null && !nome.trim().isEmpty()) {
            query.append(" AND UPPER(nome) LIKE UPPER(:nome)");
            params.put("nome", "%" + nome + "%");
        }
        if (nomeMarca != null && !nomeMarca.trim().isEmpty()) {
            query.append(" AND UPPER(marca.nome) LIKE UPPER(:nomeMarca)");
            params.put("nomeMarca", "%" + nomeMarca + "%");
        }
        if (tipoMaquina != null) {
            query.append(" AND tipoMaquina = :tipoMaquina");
            params.put("tipoMaquina", tipoMaquina);
        }

        return find(query.toString(), params);
    }
}