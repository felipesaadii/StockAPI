
package com.example.projeto_backend.service;

import com.example.projeto_backend.model.Categoria;
import com.example.projeto_backend.repository.CategoriaRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository repository;

    @InjectMocks
    private CategoriaService service;

    @Test
    void deveCadastrarCategoria() {
        Categoria categoria = new Categoria();
        categoria.setNome("Eletronicos");

        when(repository.save(categoria))
                .thenReturn(categoria);

        Categoria resultado = service.cadastrar(categoria);

        assertEquals("Eletronicos", resultado.getNome());

        verify(repository, times(1)).save(categoria);
    }

    @Test
    void deveListarCategorias() {
        Categoria categoria = new Categoria();
        categoria.setNome("Informatica");

        when(repository.findAll())
                .thenReturn(List.of(categoria));

        assertEquals(1, service.listar().size());
    }

    @Test
    void deveBloquearCategoriaInexistente() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> service.buscarPorId(99L));
    }
}
