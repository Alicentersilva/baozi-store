package com.baozi_store.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozi_store.PedidoRequest;
import com.baozi_store.model.Pedido;
import com.baozi_store.repository.PedidoRepository;
import com.baozi_store.repository.ClienteRepository;
import com.baozi_store.repository.ProdutoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @PostMapping
    public Pedido cadastrar(@RequestBody PedidoRequest dados) {

        var cliente = clienteRepository.findById(dados.getClienteId()).orElse(null);
        var produto = produtoRepository.findById(dados.getProdutoId()).orElse(null);

        if (cliente == null || produto == null) {
            throw new RuntimeException("Cliente ou produto não encontrado.");
        }

        Pedido pedido = new Pedido(
            dados.getQuantidade(),
            cliente,
            produto
        );

        return pedidoRepository.save(pedido);
    }

    @GetMapping
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        pedidoRepository.deleteById(id);
    }
}
