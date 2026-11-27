
package com.example.projeto_backend.service;

import com.example.projeto_backend.model.Produto;
import com.example.projeto_backend.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository repository;
    private final CategoriaService categoriaService;

    public ProdutoService(ProdutoRepository repository,
                          CategoriaService categoriaService) {
        this.repository = repository;
        this.categoriaService = categoriaService;
    }

    public Produto cadastrar(Produto produto) {
        produto.setId(null);
        produto.setCategoria(categoriaService.buscarPorId(
                produto.getCategoria().getId()));

        return repository.save(produto);
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Produto não encontrado"));
    }

    public Produto atualizar(Long id, Produto dados) {
        Produto produto = buscarPorId(id);

        produto.setNome(dados.getNome());
        produto.setPreco(dados.getPreco());
        produto.setCategoria(categoriaService.buscarPorId(
                dados.getCategoria().getId()));

        return repository.save(produto);
    }

    public void excluir(Long id) {
        Produto produto = buscarPorId(id);
        repository.delete(produto);
    }
}
