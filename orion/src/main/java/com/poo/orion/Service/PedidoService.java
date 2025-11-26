package com.poo.orion.Service;

import com.poo.orion.DTO.*;
import com.poo.orion.Model.*;
import com.poo.orion.Repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final CupomRepository cupomRepository;
    private final PedidoItemService pedidoItemService;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteService clienteService, CupomRepository cupomRepository, PedidoItemService pedidoItemService, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteService = clienteService;
        this.cupomRepository = cupomRepository;
        this.pedidoItemService = pedidoItemService;
        this.produtoRepository = produtoRepository;
    }

    public List<PedidoDTO> getAllPedidos() {
        return pedidoRepository.findAll()
                .stream()
                .map(PedidoDTO::from)
                .toList();
    }

    public PedidoDTO getPedidoById(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        return PedidoDTO.from(pedido);
    }

    @Transactional
    public void createPedido(FinalizarPedidoDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setDataPedido(new Date());

        Cliente cliente = this.clienteService.createCliente(new ClienteDTO(dto.nome(), dto.telefone(), dto.cpf()));
        pedido.setCliente(cliente);

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        this.pedidoItemService.createItem(dto.itens(), pedidoSalvo);
    }
}