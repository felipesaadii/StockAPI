
package com.example.projeto_backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class MovimentacaoDTO {

    @NotNull(message = "Informe o produto")
    @Positive(message = "Produto inválido")
    private Long produtoId;

    @NotNull(message = "Informe a quantidade")
    @Positive(message = "A quantidade deve ser maior que zero")
    private Integer quantidade;
}
