package com.washiner.mongo_pratica_crud.dto.request;

import jakarta.validation.constraints.NotBlank;

public record TarefaRequest(
        @NotBlank(message = "O título é obrigatório")
        String titulo,

        String descricao
) {
}
