
package com.example.projeto_backend.controller;

import com.example.projeto_backend.dto.MovimentacaoDTO;
import com.example.projeto_backend.model.Movimentacao;
import com.example.projeto_backend.service.MovimentacaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService service;

    public MovimentacaoController(
            MovimentacaoService service) {
        this.service = service;
    }

    @PostMapping("/entrada")
    public ResponseEntity<Movimentacao> entrada(
            @Valid @RequestBody MovimentacaoDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.entrada(
                        dto.getProdutoId(),
                        dto.getQuantidade()));
    }

    @PostMapping("/saida")
    public ResponseEntity<Movimentacao> saida(
            @Valid @RequestBody MovimentacaoDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.saida(
                        dto.getProdutoId(),
                        dto.getQuantidade()));
    }

    @GetMapping
    public List<Movimentacao> listar() {
        return service.listar();
    }
}
