package com.poo.orion.DTO;

import com.poo.orion.Model.PedidoItem;

public record PedidoItemGetDTO(
        Long produtoId,
        Long pedidoId,
        ProdutoDTO produto,
        int quantidade
) {
    public static PedidoItemGetDTO from(PedidoItem item) {
        return new PedidoItemGetDTO(
                item.getProduto().getIdProduto(),
                item.getPedido().getIdPedido(),
                ProdutoDTO.from(item.getProduto()),
                item.getQuantidade()
        );
    }
}

