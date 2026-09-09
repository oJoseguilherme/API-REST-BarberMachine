package io.github.ojoseguilherme.mapper;

import java.util.ArrayList;
import java.util.List;

import io.github.ojoseguilherme.dto.MaquinaRequestDTO;
import io.github.ojoseguilherme.dto.MaquinaResponseDTO;
import io.github.ojoseguilherme.model.Carregador;
import io.github.ojoseguilherme.model.CarregadorBase;
import io.github.ojoseguilherme.model.CorpoMaquina;
import io.github.ojoseguilherme.model.Lamina;
import io.github.ojoseguilherme.model.Maquina;
import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.model.TipoMaquina;

public class MaquinaMapper {

    public static Maquina toEntity(MaquinaRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Maquina maquina = new Maquina();
        Marca marca = new Marca();
        CorpoMaquina corpoMaquina = new CorpoMaquina();
        Carregador carregador = new CarregadorBase();
        List<Lamina> laminas = new ArrayList<>();

        marca.setId(dto.idMarca());
        corpoMaquina.setId(dto.idCorpoMaquina());
        carregador.setId(dto.idCarregador());

        if (dto.idsLaminas() != null) {
            for (Long idLamina : dto.idsLaminas()) {
                Lamina lamina = new Lamina();
                lamina.setId(idLamina);
                laminas.add(lamina);
            }
        }

        maquina.setNome(dto.nome());
        maquina.setMarca(marca);
        maquina.setCorpoMaquina(corpoMaquina);
        maquina.setLaminas(laminas);
        maquina.setCarregador(carregador);
        maquina.setTipoMaquina(TipoMaquina.valueOf(dto.idTipoMaquina()));
        maquina.setPrecoCusto(dto.precoCusto());
        maquina.setPreco(dto.preco());
        maquina.setEstoque(dto.estoque());

        return maquina;
    }

    public static MaquinaResponseDTO toResponseDTO(Maquina maquina) {
        if (maquina == null) {
            return null;
        }

        Marca marca = maquina.getMarca();
        CorpoMaquina corpoMaquina = maquina.getCorpoMaquina();
        Carregador carregador = maquina.getCarregador();
        TipoMaquina tipoMaquina = maquina.getTipoMaquina();
        List<Long> idsLaminas = maquina.getLaminas() != null
                ? maquina.getLaminas().stream().map(Lamina::getId).toList()
                : List.of();

        return new MaquinaResponseDTO(
                maquina.getId(),
                maquina.getNome(),
                marca != null ? marca.getId() : null,
                marca != null ? marca.getNome() : null,
                corpoMaquina != null ? corpoMaquina.getId() : null,
                idsLaminas,
                carregador != null ? carregador.getId() : null,
                tipoMaquina != null ? tipoMaquina.getId() : null,
                tipoMaquina != null ? tipoMaquina.getNome() : null,
                maquina.getPrecoCusto(),
                maquina.getPreco(),
                maquina.getEstoque());
    }
}