package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.model.Pedido;

public interface PedidoService {

    List<Pedido> findAll();

    Pedido findById(Long id);

    List<Pedido> findByCliente(Long idCliente);

    Pedido create(Pedido pedido);

    void update(Long id, Pedido pedido);

    void delete(Long id);
}
