package com.washiner.mongo_pratica_crud.dto.response;

import com.washiner.mongo_pratica_crud.domain.entity.Tarefa;

import java.time.LocalDateTime;

public record TarefaResponse(
        String id,
        String titulo,
        String descricao,
        boolean concluida,
        LocalDateTime dataCriacao
) {
    public static TarefaResponse from(Tarefa tarefa) {
        return new TarefaResponse(
                tarefa.getId(),
                tarefa.getTitulo(),
                tarefa.getDescricao(),
                tarefa.isConcluida(),
                tarefa.getDataCriacao()
        );
    }
}