package io.github.ojoseguilherme.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "bateria")
public class Bateria extends DefaultEntity {
    @NotBlank
    private String nome;
    @Positive
    private double capacidadeMAh;
    @Positive
    private double voltagem;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getCapacidadeMAh() {
        return capacidadeMAh;
    }

    public void setCapacidadeMAh(double capacidadeMAh) {
        this.capacidadeMAh = capacidadeMAh;
    }

    public double getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(double voltagem) {
        this.voltagem = voltagem;
    }

}
