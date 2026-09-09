package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.model.Lamina;
import io.github.ojoseguilherme.model.TipoLamina;
import io.github.ojoseguilherme.model.TipoMaquina;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LaminaRepository implements PanacheRepository<Lamina> {

    public PanacheQuery<Lamina> findByNome(String nome) {
        return find("UPPER(marca.nome) LIKE UPPER(?1)", "%" + nome + "%");
    }

    public PanacheQuery<Lamina> findByTipoLamina(TipoLamina tipoLamina) {
        return find("tipoLamina", tipoLamina);
    }

    public PanacheQuery<Lamina> findByMarca(Long idMarca) {
        return find("marca.id", idMarca);
    }

    public PanacheQuery<Lamina> findByTipoMaquina(TipoMaquina tipoMaquina) {
        return find("tipoMaquina", tipoMaquina);
    }

    public boolean existsByAtributos(Long idMarca, TipoLamina tipoLamina, TipoMaquina tipoMaquina) {
        return count("marca.id = ?1 AND tipoLamina = ?2 AND tipoMaquina = ?3", idMarca, tipoLamina,
                tipoMaquina) > 0;
    }

    public boolean existsByAtributosAndIdNot(Long idMarca, TipoLamina tipoLamina, TipoMaquina tipoMaquina, Long id) {
        return count("marca.id = ?1 AND tipoLamina = ?2 AND tipoMaquina = ?3 AND id <> ?4", idMarca, tipoLamina,
                tipoMaquina, id) > 0;
    }
}
