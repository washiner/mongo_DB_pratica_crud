package com.washiner.mongo_pratica_crud.service;

import com.washiner.mongo_pratica_crud.domain.entity.Tarefa;
import com.washiner.mongo_pratica_crud.dto.request.TarefaRequest;
import com.washiner.mongo_pratica_crud.dto.response.TarefaResponse;
import com.washiner.mongo_pratica_crud.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public TarefaResponse criar(TarefaRequest request) {
        Tarefa tarefa = Tarefa.builder()
                .titulo(request.titulo())
                .descricao(request.descricao())
                .concluida(false)
                .dataCriacao(LocalDateTime.now())
                .build();

        Tarefa salva = tarefaRepository.save(tarefa);
        return TarefaResponse.from(salva);
    }

    public List<TarefaResponse> listarTodas() {
        return tarefaRepository.findAll()
                .stream()
                .map(TarefaResponse::from)
                .toList();
    }

    public TarefaResponse buscarPorId(String id) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
        return TarefaResponse.from(tarefa);
    }

    public TarefaResponse atualizar(String id, TarefaRequest request) {
        Tarefa tarefa = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));

        tarefa.setTitulo(request.titulo());
        tarefa.setDescricao(request.descricao());

        Tarefa atualizada = tarefaRepository.save(tarefa);
        return TarefaResponse.from(atualizada);
    }

    public void deletar(String id) {
        tarefaRepository.deleteById(id);
    }
}
