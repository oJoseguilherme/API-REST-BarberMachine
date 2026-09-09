package io.github.ojoseguilherme.service;

import java.util.List;

import io.github.ojoseguilherme.exception.ValidationException;
import io.github.ojoseguilherme.model.Cliente;
import io.github.ojoseguilherme.model.Pedido;
import io.github.ojoseguilherme.repository.ClienteRepository;
import io.github.ojoseguilherme.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class PedidoServiceImpl implements PedidoService {

    @Inject
    PedidoRepository repository;

    @Inject
    ClienteRepository clienteRepository;

    @Override
    public List<Pedido> findAll() {
        return repository.findAll().list();
    }

    @Override
    public Pedido findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public List<Pedido> findByCliente(Long idCliente) {
        return repository.findByClienteId(idCliente);
    }

    @Override
    @Transactional
    public Pedido create(Pedido pedido) {
        if (pedido == null || pedido.getCliente() == null || pedido.getCliente().getId() == null) {
            throw new ValidationException("O pedido precisa de um cliente válido.", "idCliente");
        }

        Cliente cliente = clienteRepository.findById(pedido.getCliente().getId());
        if (cliente == null) {
            throw new ValidationException("Cliente não encontrado para o pedido.", "idCliente");
        }

        pedido.setCliente(cliente);
        repository.persistAndFlush(pedido);
        return pedido;
    }

    @Override
    @Transactional
    public void update(Long id, Pedido pedido) {
        Pedido existente = findById(id);
        if (existente == null) {
            throw new ValidationException("Pedido não encontrado.", "id");
        }

        existente.setStatus(pedido.getStatus());
        existente.setTotal(pedido.getTotal());
        if (pedido.getItens() != null) {
            pedido.getItens().forEach(item -> item.setPedido(existente));
        }
        existente.setItens(pedido.getItens());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
