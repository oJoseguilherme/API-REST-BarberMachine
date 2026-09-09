package io.github.ojoseguilherme.converter;

import io.github.ojoseguilherme.model.TipoMaquina;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class TipoMaquinaConverter implements AttributeConverter<TipoMaquina, Long> {

    @Override
    public Long convertToDatabaseColumn(TipoMaquina tipoMaquina) {
        return tipoMaquina == null ? null : tipoMaquina.getId();
    }

    @Override
    public TipoMaquina convertToEntityAttribute(Long id) {
        return TipoMaquina.valueOf(id);
    }
}
