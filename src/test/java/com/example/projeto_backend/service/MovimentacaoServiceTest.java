
package com.example.projeto_backend.service;

import com.example.projeto_backend.model.Produto;
import com.example.projeto_backend.model.Movimentacao;
import com.example.projeto_backend.repository.ProdutoRepository;
import com.example.projeto_backend.repository.MovimentacaoRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MovimentacaoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @Mock
    private MovimentacaoRepository movimentacaoRepository;

    @InjectMocks
    private MovimentacaoService service;

    private Produto produto;

    @BeforeEach
    void configurar() {
        produto = new Produto();
        produto.setId(1L);
        produto.setNome("Teclado");
        produto.setQuantidade(10);
    }

    @Test
    void deveRealizarEntrada() {
        when(produtoRepository.findById(1L))
                .thenReturn(Optional.of(produto));

        when(movimentacaoRepository.save(any(Movimentacao.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Movimentacao resultado = service.entrada(1L, 5);

        assertEquals(15, produto.getQuantidade());
        assertEquals("ENTRADA", resultado.getTipo());

        verify(produtoRepository, times(1)).save(produto);
    }

    @Test
    void deveRealizarSaida() {
        when(produtoRepository.findById(1L))
                .thenReturn(Optional.of(produto));

        when(movimentacaoRepository.save(any(Movimentacao.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Movimentacao resultado = service.saida(1L, 4);

        assertEquals(6, produto.getQuantidade());
        assertEquals("SAIDA", resultado.getTipo());
    }

    @Test
    void deveBloquearEstoqueInsuficiente() {
        when(produtoRepository.findById(1L))
                .thenReturn(Optional.of(produto));

        IllegalArgumentException erro = assertThrows(
                IllegalArgumentException.class,
                () -> service.saida(1L, 20));

        assertEquals("Estoque insuficiente", erro.getMessage());

        verify(produtoRepository, never()).save(any());
        verify(movimentacaoRepository, never()).save(any());
    }

    @Test
    void deveBloquearProdutoInexistente() {
        when(produtoRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> service.entrada(99L, 5));

        verify(movimentacaoRepository, never()).save(any());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -5})
    void deveBloquearQuantidadeInvalida(int quantidade) {

        assertThrows(IllegalArgumentException.class,
                () -> service.entrada(1L, quantidade));

        verifyNoInteractions(produtoRepository);
        verifyNoInteractions(movimentacaoRepository);
    }

    @Test
    void devePermitirSaidaDoEstoqueTotal() {
        when(produtoRepository.findById(1L))
                .thenReturn(Optional.of(produto));

        when(movimentacaoRepository.save(any(Movimentacao.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        service.saida(1L, 10);

        assertEquals(0, produto.getQuantidade());
    }
}
