package com.poo.orion.Service;

import com.poo.orion.DTO.PedidoItemDTO;
import com.poo.orion.DTO.PedidoItemGetDTO;
import com.poo.orion.Model.Pedido;
import com.poo.orion.Model.PedidoItem;
import com.poo.orion.Model.Produto;
import com.poo.orion.Repository.PedidoItemRepository;
import com.poo.orion.Repository.PedidoRepository;
import com.poo.orion.Repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoItemService {

    private final PedidoItemRepository pedidoItemRepository;
    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoItemService(PedidoItemRepository pedidoItemRepository,
                             PedidoRepository pedidoRepository,
                             ProdutoRepository produtoRepository) {
        this.pedidoItemRepository = pedidoItemRepository;
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
    }

    public List<PedidoItemGetDTO> getAllPedidoItem() {
        return pedidoItemRepository.findAll()
                .stream()
                .map(PedidoItemGetDTO::from)
                .toList();
    }

    public void createItem(List<PedidoItemDTO> items, Pedido pedido) {

        List<Long> produtoIds = items.stream().map(PedidoItemDTO::produtoId).toList();
        List<Produto> produtos = this.produtoRepository.findAllById(produtoIds);

        List<PedidoItem> pedidoItens = produtos.stream().map(produto -> {
            Integer quantidade = items
                .stream()
                .filter(item -> produto.getIdProduto().equals(item.produtoId()))
                .findFirst()
                .map(PedidoItemDTO::quantidade)
                .orElseThrow();

            if (produto.getEstoque() < quantidade) {
                throw new RuntimeException("Estoque insuficiente para o produto: " + produto.getNome());
            }

            produto.setEstoque(produto.getEstoque() - quantidade);
            produtoRepository.save(produto);

            PedidoItem item = new PedidoItem();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(quantidade);
            return item;
        }).toList();

        pedidoItemRepository.saveAll(pedidoItens);
    }
}
