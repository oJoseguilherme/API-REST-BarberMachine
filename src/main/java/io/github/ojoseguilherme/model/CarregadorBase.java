package io.github.ojoseguilherme.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("BASE")
public class CarregadorBase extends Carregador {
    private boolean possuiDock;
    private boolean indicadorLED;

    public boolean isPossuiDock() {
        return possuiDock;
    }

    public void setPossuiDock(boolean possuiDock) {
        this.possuiDock = possuiDock;
    }

    public boolean isIndicadorLED() {
        return indicadorLED;
    }

    public void setIndicadorLED(boolean indicadorLED) {
        this.indicadorLED = indicadorLED;
    }
}