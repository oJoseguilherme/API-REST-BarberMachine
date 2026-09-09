package io.github.ojoseguilherme.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

@Entity
@DiscriminatorValue("USB")
public class CarregadorUsb extends Carregador {
    @NotBlank
    private String tipoEntrada;
    private boolean compativelPowerBank;

    public String getTipoEntrada() {
        return tipoEntrada;
    }

    public void setTipoEntrada(String tipoEntrada) {
        this.tipoEntrada = tipoEntrada;
    }

    public boolean isCompativelPowerBank() {
        return compativelPowerBank;
    }

    public void setCompativelPowerBank(boolean compativelPowerBank) {
        this.compativelPowerBank = compativelPowerBank;
    }
}