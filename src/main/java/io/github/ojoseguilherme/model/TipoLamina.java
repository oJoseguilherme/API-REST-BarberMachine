package io.github.ojoseguilherme.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

@JsonFormat(shape = Shape.OBJECT)
public enum TipoLamina {
    FADE(1L, "Fade"),
    TAPPER(2L, "Tapper"),
    ACABAMENTO(3L, "Acabamento"),
    SHAVING(4L, "Shaving");

    private final Long ID;
    private final String NOME;

    private TipoLamina(Long iD, String nOME) {
        ID = iD;
        NOME = nOME;
    }

    public Long getID() {
        return ID;
    }

    public String getNOME() {
        return NOME;
    }

    public static TipoLamina valueOf(Long id) {
        if (id == null)
            return null;

        for (TipoLamina tipoLamina : TipoLamina.values()) {
            if (tipoLamina.getID().equals(id))
                return tipoLamina;
        }
        return null;
    }
}
