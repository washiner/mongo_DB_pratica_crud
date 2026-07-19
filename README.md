# mongo-pratica-crud

Projeto de estudo isolado para fixar CRUD completo com **MongoDB** e **Spring Data MongoDB**, mantendo a mesma estrutura profissional de camadas usada nos demais projetos (Controller → Service → Repository, Request/Response separados da Entity).

## 🎯 Objetivo

Aprender MongoDB na prática, comparando lado a lado com o que já era dominado em JPA/PostgreSQL: Documento, Coleção, `@Document`, `MongoRepository`, e as diferenças reais de comportamento entre banco relacional e não-relacional.

## 🧱 Stack

- Java 21
- **Spring Boot 4.0.7** (versão diferente da stack principal 3.5.x — indisponibilidade da 3.5 no gerador do projeto no momento da criação)
- Spring Web, Spring Data MongoDB, Lombok, Validation, DevTools
- Docker / Docker Compose (MongoDB + Mongo Express)

## 🏗️ Arquitetura

```
mongo-pratica-crud/
├── docker-compose.yml
├── pom.xml
├── src/main/resources/application.yml
└── src/main/java/com/washiner/mongo_pratica_crud/
    ├── domain/entity/
    │   └── Tarefa.java          → @Document(collection = "tarefas")
    ├── dto/
    │   ├── request/TarefaRequest.java
    │   └── response/TarefaResponse.java
    ├── repository/
    │   └── TarefaRepository.java → MongoRepository<Tarefa, String>
    ├── service/
    │   └── TarefaService.java
    └── controller/
        └── TarefaController.java → /v1/tarefas
```

Estrutura de pacotes segue o mesmo padrão profissional usado nos outros projetos (domain/dto/repository/service/controller), diferente do `kafka-pratica-isolada` (que organizou por papel no protocolo) - aqui é CRUD tradicional.

## 📦 Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/v1/tarefas` | Cria nova tarefa |
| GET | `/v1/tarefas` | Lista todas as tarefas |
| GET | `/v1/tarefas/{id}` | Busca tarefa por id |
| PUT | `/v1/tarefas/{id}` | Atualiza título e descrição |
| DELETE | `/v1/tarefas/{id}` | Remove tarefa |

## 🔍 Visualização do banco

MongoDB não tem cliente visual nativo tipo pgAdmin — este projeto sobe o **Mongo Express** junto no Docker Compose (`localhost:8081`), permitindo inspecionar coleções e documentos sem instalar nada extra.

## 🐛 Troubleshooting real (parte do aprendizado)

1. **`Command insert requires authentication`** — projeto gerado em Spring Boot 4.0.7, onde a propriedade de conexão do Mongo mudou de `spring.data.mongodb.uri` para `spring.mongodb.uri` (o prefixo `data` foi removido nesta major version). A configuração no formato antigo era ignorada silenciosamente, conectando sem credenciais.
2. **"Could not send request" no Postman** — causa real era a palavra "post" colada por engano no campo de URL durante um copiar/colar, gerando `Invalid protocol: post http:`. Identificado através do Postman Console (`View → Show Postman Console`), que expõe o erro de rede real por trás da mensagem genérica da tela principal.

Detalhes completos de cada troubleshooting estão no `tome_nota` de estudo.

## ▶️ Como rodar

```bash
docker compose up -d
# rodar a aplicação (IntelliJ ou terminal)
curl -X POST "http://localhost:8080/v1/tarefas" -H "Content-Type: application/json" -d "{\"titulo\":\"Estudar MongoDB\",\"descricao\":\"teste\"}"
```

Visualizar dados: `http://localhost:8081` (Mongo Express — login padrão `admin`/`pass`).

Created By = Washiner Takeuchi