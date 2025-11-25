package com.poo.orion.DTO;

import com.poo.orion.Model.Pedido;
import com.poo.orion.Model.PedidoItem;
import com.poo.orion.Model.Produto;

import java.math.BigDecimal;

public record PedidoItemDTO(
        Long idItem,
        Long pedido,
        Long produtoId,
        int quantidade
) {
    public static PedidoItemDTO from(PedidoItem item) {
        return new PedidoItemDTO(
                item.getIdItem(),
                item.getPedido().getIdPedido(),
                item.getProduto().getIdProduto(),
                item.getQuantidade()
        );
    }
}