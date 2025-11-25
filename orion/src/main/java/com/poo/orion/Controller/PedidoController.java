package com.poo.orion.Controller;

import com.poo.orion.DTO.FinalizarPedidoDTO;
import com.poo.orion.DTO.PedidoDTO;
import com.poo.orion.Service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Listar todos os pedidos
    @GetMapping
    public ResponseEntity<List<PedidoDTO>> getAllPedidos() {
        List<PedidoDTO> pedidos = pedidoService.getAllPedidos();
        return ResponseEntity.ok(pedidos);
    }

    // Buscar pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> getPedidoById(@PathVariable Long id) {
        PedidoDTO pedido = pedidoService.getPedidoById(id);
        return ResponseEntity.ok(pedido);
    }

    // Finalizar carrinho e criar pedido
    @PostMapping("/finalizar")
    public ResponseEntity<Void> finalizarPedido(@RequestBody FinalizarPedidoDTO dto) {
        pedidoService.createPedido(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}