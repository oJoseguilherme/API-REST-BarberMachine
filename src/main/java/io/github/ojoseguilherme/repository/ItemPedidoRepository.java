package io.github.ojoseguilherme.repository;

import io.github.ojoseguilherme.dto.ProdutoVendidoDTO;
import io.github.ojoseguilherme.model.ItemPedido;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class ItemPedidoRepository implements PanacheRepository<ItemPedido> {
    
    public List<ProdutoVendidoDTO> findTopSellers() {
        return getEntityManager()
            .createQuery(
                "SELECT new io.github.ojoseguilherme.dto.ProdutoVendidoDTO(i.idProduto, i.nomeProduto, SUM(i.quantidade)) " +
                "FROM ItemPedido i " +
                "WHERE i.pedido.status = io.github.ojoseguilherme.model.PedidoStatus.PAGO " +
                "GROUP BY i.idProduto, i.nomeProduto " +
                "ORDER BY SUM(i.quantidade) DESC", ProdutoVendidoDTO.class)
            .setMaxResults(10)
            .getResultList();
    }
}
