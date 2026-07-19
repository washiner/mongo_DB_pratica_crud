package com.washiner.mongo_pratica_crud.repository;

import com.washiner.mongo_pratica_crud.domain.entity.Tarefa;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TarefaRepository extends MongoRepository<Tarefa, String> {
}
