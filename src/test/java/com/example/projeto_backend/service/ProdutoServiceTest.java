
package com.example.projeto_backend.service;

import com.example.projeto_backend.model.Categoria;
import com.example.projeto_backend.model.Produto;
import com.example.projeto_backend.repository.ProdutoRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository repository;

    @Mock
    private CategoriaService categoriaService;

    @InjectMocks
    private ProdutoService service;

    @Test
    void deveCadastrarProduto() {
        Categoria categoria = new Categoria();
        categoria.setId(1L);
        categoria.setNome("Eletronicos");

        Produto produto = new Produto();
        produto.setNome("Mouse");
        produto.setPreco(new BigDecimal("50.00"));
        produto.setQuantidade(10);
        produto.setCategoria(categoria);

        when(categoriaService.buscarPorId(1L))
                .thenReturn(categoria);

        when(repository.save(produto))
                .thenReturn(produto);

        Produto resultado = service.cadastrar(produto);

        assertEquals("Mouse", resultado.getNome());
        assertEquals(10, resultado.getQuantidade());

        verify(repository, times(1)).save(produto);
    }

    @Test
    void deveBuscarProdutoPorId() {
        Produto produto = new Produto();
        produto.setId(1L);
        produto.setNome("Teclado");

        when(repository.findById(1L))
                .thenReturn(Optional.of(produto));

        Produto resultado = service.buscarPorId(1L);

        assertEquals("Teclado", resultado.getNome());
    }

    @Test
    void deveBloquearProdutoInexistente() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> service.buscarPorId(99L));
    }

    @Test
    void deveExcluirProduto() {
        Produto produto = new Produto();
        produto.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(produto));

        service.excluir(1L);

        verify(repository, times(1)).delete(produto);
    }
}
