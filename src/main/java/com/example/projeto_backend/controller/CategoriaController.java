
package com.example.projeto_backend.controller;

import com.example.projeto_backend.dto.CategoriaDTO;
import com.example.projeto_backend.model.Categoria;
import com.example.projeto_backend.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Categoria> cadastrar(
            @Valid @RequestBody CategoriaDTO dto) {

        Categoria categoria = new Categoria();
        categoria.setNome(dto.getNome());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.cadastrar(categoria));
    }

    @GetMapping
    public List<Categoria> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Categoria buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}
