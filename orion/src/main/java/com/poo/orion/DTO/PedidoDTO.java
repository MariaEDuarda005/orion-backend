package com.poo.orion.DTO;

import com.poo.orion.Model.Pedido;

import java.math.BigDecimal;
import java.util.List;

public record PedidoDTO(
        Long idPedido,
        Long clienteId,
        Long cupomId,
        BigDecimal total,
        List<PedidoItemGetDTO> itens
) {
    public static PedidoDTO from(Pedido p) {

        BigDecimal total = p.getItens().stream()
                .map(i -> i.getProduto().getPreco()
                        .multiply(BigDecimal.valueOf(i.getQuantidade()))
                )
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new PedidoDTO(
                p.getIdPedido(),
                p.getIdCliente(),
                p.getIdCupom(),
                total,
                p.getItens().stream()
                        .map(PedidoItemGetDTO::from)
                        .toList()
        );
    }
}
