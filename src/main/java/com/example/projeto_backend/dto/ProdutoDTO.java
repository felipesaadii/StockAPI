
package com.example.projeto_backend.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProdutoDTO {

    @NotBlank(message = "O nome do produto é obrigatório")
    private String nome;

    @NotNull(message = "Informe o preço")
    @Positive(message = "O preço deve ser maior que zero")
    private BigDecimal preco;

    @NotNull(message = "Informe a quantidade")
    @PositiveOrZero(message = "A quantidade não pode ser negativa")
    private Integer quantidade;

    @NotNull(message = "Informe a categoria")
    @Positive(message = "Categoria inválida")
    private Long categoriaId;
}
