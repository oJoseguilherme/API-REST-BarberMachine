package io.github.ojoseguilherme.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

@Entity
public class CorpoMaquina extends DefaultEntity {
    @ManyToOne
    private Bateria bateria;
    private double peso;
    private double potenciaMotor;

    public Bateria getBateria() {
        return bateria;
    }

    public void setBateria(Bateria bateria) {
        this.bateria = bateria;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPotenciaMotor() {
        return potenciaMotor;
    }

    public void setPotenciaMotor(double potenciaMotor) {
        this.potenciaMotor = potenciaMotor;
    }

}
