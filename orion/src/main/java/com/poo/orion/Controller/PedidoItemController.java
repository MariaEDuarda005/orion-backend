package com.poo.orion.Controller;

import com.poo.orion.DTO.PedidoItemGetDTO;
import com.poo.orion.Service.PedidoItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido-itens")
public class PedidoItemController {

    private final PedidoItemService pedidoItemService;

    public PedidoItemController(PedidoItemService pedidoItemService) {
        this.pedidoItemService = pedidoItemService;
    }

    @GetMapping
    public ResponseEntity<List<PedidoItemGetDTO>> getAllItens(){
        List<PedidoItemGetDTO> itens = pedidoItemService.getAllPedidoItem();
        return ResponseEntity.ok(itens);
    }
}
