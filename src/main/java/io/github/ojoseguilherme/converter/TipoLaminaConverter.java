package io.github.ojoseguilherme.converter;

import io.github.ojoseguilherme.model.TipoLamina;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class TipoLaminaConverter implements AttributeConverter<TipoLamina, Long>{

   @Override
   public Long convertToDatabaseColumn (TipoLamina tipoLamina){
    return tipoLamina == null? null: tipoLamina.getID();
   } 
   @Override
   public TipoLamina convertToEntityAttribute(Long id){
    return TipoLamina.valueOf(id);
   }

}
