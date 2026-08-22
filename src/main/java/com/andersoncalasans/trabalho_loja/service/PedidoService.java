package com.andersoncalasans.trabalho_loja.service;

import com.andersoncalasans.trabalho_loja.model.Cliente;
import com.andersoncalasans.trabalho_loja.model.Pedido;
import com.andersoncalasans.trabalho_loja.model.Produto;
import com.andersoncalasans.trabalho_loja.repository.ClienteRepository;
import com.andersoncalasans.trabalho_loja.repository.PedidoRepository;
import com.andersoncalasans.trabalho_loja.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(
            PedidoRepository pedidoRepository,
            ClienteRepository clienteRepository,
            ProdutoRepository produtoRepository) {

        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public Pedido criar(Pedido pedido) {

        Cliente cliente = clienteRepository.findById(
                pedido.getCliente().getId()
        ).orElseThrow(() ->
                new RuntimeException(
                        "Cliente não encontrado: "
                        + pedido.getCliente().getId()
                )
        );

        Produto produto = produtoRepository.findById(
                pedido.getProduto().getId()
        ).orElseThrow(() ->
                new RuntimeException(
                        "Produto não encontrado: "
                        + pedido.getProduto().getId()
                )
        );

        pedido.setCliente(cliente);
        pedido.setProduto(produto);

        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Pedido não encontrado: " + id
                        )
                );
    }

    public void excluir(Long id) {
        Pedido pedido = buscarPorId(id);
        pedidoRepository.delete(pedido);
    }
}
