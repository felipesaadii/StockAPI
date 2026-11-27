
package com.example.projeto_backend.service;

import com.example.projeto_backend.model.Produto;
import com.example.projeto_backend.model.Movimentacao;
import com.example.projeto_backend.repository.ProdutoRepository;
import com.example.projeto_backend.repository.MovimentacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MovimentacaoService {

    private final ProdutoRepository produtoRepository;
    private final MovimentacaoRepository movimentacaoRepository;

    public MovimentacaoService(
            ProdutoRepository produtoRepository,
            MovimentacaoRepository movimentacaoRepository) {

        this.produtoRepository = produtoRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional
    public Movimentacao entrada(Long produtoId, Integer quantidade) {
        return movimentar(produtoId, quantidade, "ENTRADA");
    }

    @Transactional
    public Movimentacao saida(Long produtoId, Integer quantidade) {
        return movimentar(produtoId, quantidade, "SAIDA");
    }

    private Movimentacao movimentar(Long produtoId,
                                    Integer quantidade,
                                    String tipo) {

        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero");
        }

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Produto não encontrado"));

        if (tipo.equals("ENTRADA")) {
            produto.setQuantidade(
                    produto.getQuantidade() + quantidade);
        } else {
            if (produto.getQuantidade() < quantidade) {
                throw new IllegalArgumentException(
                        "Estoque insuficiente");
            }

            produto.setQuantidade(
                    produto.getQuantidade() - quantidade);
        }

        produtoRepository.save(produto);

        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setProduto(produto);
        movimentacao.setQuantidade(quantidade);
        movimentacao.setTipo(tipo);
        movimentacao.setData(LocalDateTime.now());

        return movimentacaoRepository.save(movimentacao);
    }

    public List<Movimentacao> listar() {
        return movimentacaoRepository.findAll();
    }
}
