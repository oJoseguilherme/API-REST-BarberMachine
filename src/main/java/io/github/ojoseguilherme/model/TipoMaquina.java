package io.github.ojoseguilherme.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

@JsonFormat(shape = Shape.OBJECT)
public enum TipoMaquina {
MAQUINA_CORTE(1L, "Máquina de Corte"),
MAQUINA_ACABAMENTO(2L, "Máquina de Acabamento"),
SHAVING(3L, "Máquina de Barbear"),
DEPILACAO_NASAL(4L, "Máquina de Depilação Nasal"),
DEPILACAO_INTIMA(5L, "Máquina de Depilação Intima");

    private final Long id;
    private final String nome;

    private TipoMaquina(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
    
    public static TipoMaquina valueOf(Long id) {
        if (id == null)
            return null;

        for (TipoMaquina tipoMaquina : TipoMaquina.values()) {
            if (tipoMaquina.getId().equals(id))
                return tipoMaquina;
        }
        return null;
    }





}
