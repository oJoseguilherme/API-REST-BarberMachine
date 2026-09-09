package io.github.ojoseguilherme.model;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorType;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "carregador")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.STRING)
public abstract class Carregador extends DefaultEntity {
    @ManyToOne
    private Marca marca;
    @Positive
    private double potenciaWatts;
    @Positive
    private double comprimentoCabo;

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public double getPotenciaWatts() {
        return potenciaWatts;
    }

    public void setPotenciaWatts(double potenciaWatts) {
        this.potenciaWatts = potenciaWatts;
    }

    public double getComprimentoCabo() {
        return comprimentoCabo;
    }

    public void setComprimentoCabo(double comprimentoCabo) {
        this.comprimentoCabo = comprimentoCabo;
    }

}
