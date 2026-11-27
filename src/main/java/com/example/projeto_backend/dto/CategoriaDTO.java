
package com.example.projeto_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoriaDTO {

    @NotBlank(message = "O nome da categoria é obrigatório")
    private String nome;
}
