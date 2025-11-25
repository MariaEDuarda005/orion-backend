package com.poo.orion.DTO;

import java.util.List;

public record FinalizarPedidoDTO(
    Long cupomId,
    String nome,
    String cpf,
    String telefone,
    List<PedidoItemDTO> itens
) {
}
