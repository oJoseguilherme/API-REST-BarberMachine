package io.github.ojoseguilherme.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class Lamina extends DefaultEntity {
    @ManyToOne
    private Marca marca;
    private TipoLamina tipoLamina;
    private TipoMaquina tipoMaquina;

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public TipoLamina getTipoLamina() {
        return tipoLamina;
    }

    public void setTipoLamina(TipoLamina tipoLamina) {
        this.tipoLamina = tipoLamina;
    }

    public TipoMaquina getTipoMaquina() {
        return tipoMaquina;
    }

    public void setTipoMaquina(TipoMaquina tipoMaquina) {
        this.tipoMaquina = tipoMaquina;
    }

}
