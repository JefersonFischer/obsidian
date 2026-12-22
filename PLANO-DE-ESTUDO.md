# Plano de estudo

Da base ao avançado em **130 sessões de 1 hora**, cerca de **27 semanas** com uma sessão por dia útil. As estimativas são iniciais: ajuste-as depois dos dois primeiros módulos.

Primeira vez aqui? Leia antes [como estudar por este projeto](COMO-ESTUDAR.md).

Os mapas trazem as notas em ordem: [[Mapa de Fundamentos]], [[Mapa de System Design]] e [[Mapa de IA aplicada]].

## Para quem é

| Perfil | Como usar |
| --- | --- |
| Iniciante | Siga a ordem. Você só precisa saber programar o básico: variáveis, funções, classes. |
| Experiente | Tente o "Dominado quando" de cada módulo **sem consultar**. Se conseguir, pule; se não, estude só as lacunas. |

## Uma sessão de 1 hora

| Tempo | O que fazer |
| --- | --- |
| 10 min | Flashcards do dia |
| 30 min | Uma ou duas notas novas, ou o projeto |
| 15 min | Exercício, sem consultar |
| 5 min | Anotar o que ficou confuso e atualizar a tag |

## Código

Os exemplos e projetos ficam neste repositório, em `src/`, e rodam com Maven e Java 25. Veja "Rodar os exemplos" no [README](README.md).

## A semana

- **Quatro sessões** na trilha principal (módulos 0 a 11).
- **Uma sessão** na trilha de IA (módulo 12), junto com o curso do Rodrigo Branas.
- **Semanas 5, 9, 14, 18 e 22:** a sessão de IA dá lugar a um ponto de revisão.

## Calendário

| Semanas | Trilha principal | Trilha de IA |
| --- | --- | --- |
| 1 a 4 | 0, 1 e 2 | Token a Alucinação |
| 5 a 8 | 3 e 4 | Prompt a Custo e latência de LLM |
| 8 a 13 | 5 e 6 | Streaming de resposta a Chunking |
| 13 a 17 | 7 e 8 | RAG a Avaliação de LLM |
| 17 a 21 | 9 e 10 | Tool calling a MCP |
| 21 a 27 | 11 | Memória de agente a Observabilidade de LLM |

O curso manda na ordem da trilha de IA. Ponto de partida: módulo *Fundamentos das LLMs*. Conforme os próximos módulos forem conhecidos, reordene as notas do módulo 12.

## Pontos de revisão e simulados

| Semana | Simulado de System Design, 30 min |
| --- | --- |
| 5 | Explicar o caminho completo de um pedido na web |
| 9 | Contador de visitas que não perde contagem com acessos simultâneos |
| 14 | Encurtador de URL com um único banco de dados |
| 18 | Pagamento com parceiro instável |
| 22 | Notificações para um milhão de usuários |

O módulo 11 traz os simulados completos, de 45 minutos. Nos outros 30 minutos do ponto de revisão, use o grafo:

1. Abra o **Graph View** e pinte `tag:#duvida`, `tag:#revisar` e `tag:#dominado` com cores diferentes.
2. Comece pelas notas em `#duvida` que têm mais ligações: elas travam mais assuntos.
3. Procure notas isoladas e crie a ligação que falta.
4. Refaça sem consultar um exercício de um módulo antigo.

## Módulos

| # | Módulo | Sessões | Pré-requisitos |
| --- | --- | --- | --- |
| 0 | Como estudar | 1 | nenhum |
| 1 | Ferramentas do dia a dia | 4 | 0 |
| 2 | Redes e web | 8 | 1 |
| 3 | Sistema operacional e concorrência | 8 | 2 |
| 4 | Estruturas de dados e algoritmos | 8 | 1 |
| 5 | JVM e Spring Boot | 10 | 3, 4 |
| 6 | Bancos de dados | 10 | 3, 4 |
| 7 | APIs e mensageria | 8 | 2, 6 |
| 8 | Segurança | 8 | 2, 7 |
| 9 | Arquitetura, testes e comunicação técnica | 10 | 5, 7 |
| 10 | Cloud e observabilidade | 6 | 1, 9 |
| 11 | System Design, resiliência e fintech | 27 | 6, 7, 10 |
| 12 | IA aplicada | 22 | 0; RAG pede 6 e agentes em produção pedem 7 |

### 0. Como estudar

Usar o cofre e estudar de um jeito que fixa.

- **Sessões:** 1 · **Pré-requisitos:** nenhum · **Mapa:** Fundamentos
- **Notas, em ordem:** Recuperação ativa, Repetição espaçada, Prática deliberada, Intercalação.
- **Ligações principais:** Recuperação ativa → flashcards de todos os módulos.
- **Projeto:** Criar uma nota própria a partir do modelo e revisá-la no dia seguinte.
- **Dominado quando:** Explica por que reler é pior que tentar lembrar.

### 1. Ferramentas do dia a dia

Trabalhar no terminal, versionar código e rodar serviços localmente.

- **Sessões:** 4 · **Pré-requisitos:** 0 · **Mapa:** Fundamentos
- **Notas, em ordem:** Terminal Linux, Git, Docker básico, Depuração, Projeto - Ambiente de pagamentos.
- **Ligações principais:** Docker básico → Contêiner; Depuração → Logs.
- **Projeto:** PostgreSQL da API de pagamentos com Docker Compose e correção de um centavo que some.
- **Dominado quando:** Resolve um conflito de merge e encontra um bug com breakpoint, sem ajuda.

### 2. Redes e web

Entender o caminho de um pedido na rede e onde ele pode falhar.

- **Sessões:** 8 · **Pré-requisitos:** 1 · **Mapa:** Fundamentos
- **Notas, em ordem:** Modelo cliente-servidor, Endereço IP e porta, DNS, TCP, UDP, HTTP, Códigos de status HTTP, TLS, Latência e throughput, Reuso de conexões, Timeout, Projeto - Cliente de pagamentos.
- **Ligações principais:** Timeout → Retry, Idempotência; Latência e throughput → Custo e latência de LLM.
- **Projeto:** Cliente HTTP contra um banco parceiro falso e lento.
- **Dominado quando:** Conta de memória o que acontece ao acessar uma URL e explica por que timeout não é falha.

### 3. Sistema operacional e concorrência

Entender como programas dividem processador e memória, e o que quebra quando rodam juntos.

- **Sessões:** 8 · **Pré-requisitos:** 2 · **Mapa:** Fundamentos
- **Notas, em ordem:** Processo, Thread, Memória virtual, Bloqueante e não bloqueante, Pool de threads, Race condition, Lock, Deadlock, Operação atômica.
- **Ligações principais:** Pool de threads → Timeout; Lock → Isolamento de transações, Lock distribuído.
- **Projeto:** Provocar e corrigir um saldo errado por débitos simultâneos.
- **Dominado quando:** Prevê o resultado de um código concorrente com defeito e propõe duas correções.

### 4. Estruturas de dados e algoritmos

Escolher a estrutura certa e estimar o custo de uma operação.

- **Sessões:** 8 · **Pré-requisitos:** 1 · **Mapa:** Fundamentos
- **Notas, em ordem:** Big O, Array e lista ligada, Hash table, Pilha e fila, Árvore de busca, Heap de prioridade, Busca binária, Ordenação, Grafo.
- **Ligações principais:** Hash table → Cache, Sharding; Árvore de busca → Índice; Grafo → Banco vetorial.
- **Projeto:** Implementar um cache LRU (Least Recently Used, menos usado recentemente).
- **Dominado quando:** Justifica a complexidade da própria solução e resolve problemas médios em cerca de 30 minutos.

### 5. JVM e Spring Boot

Saber o que acontece por baixo do código Kotlin e do framework.

- **Sessões:** 10 · **Pré-requisitos:** 3, 4 · **Mapa:** Fundamentos
- **Notas, em ordem:** Bytecode e JIT, Stack e heap, Garbage collector, Vazamento de memória, Coroutines, Virtual threads, Injeção de dependência, Ciclo de uma requisição no Spring, Transação no Spring, Pool de conexões do banco.
- **Ligações principais:** Garbage collector → Latência e throughput; Pool de conexões do banco → Reuso de conexões.
- **Projeto:** API de pagamentos em Spring Boot; provocar um vazamento de memória e achá-lo no heap dump.
- **Dominado quando:** Explica por que @Transactional não funciona em uma chamada interna da própria classe.

### 6. Bancos de dados

Modelar dados, acelerar consultas e manter tudo correto com acesso simultâneo.

- **Sessões:** 10 · **Pré-requisitos:** 3, 4 · **Mapa:** Fundamentos
- **Notas, em ordem:** Modelagem relacional, Normalização, Índice, Plano de execução, Transação e ACID, Isolamento de transações, Lock otimista e pessimista, Migração de esquema, Replicação, Relacional ou NoSQL.
- **Ligações principais:** Índice → Árvore de busca; Replicação → Consistência eventual; Relacional ou NoSQL → Banco vetorial.
- **Projeto:** Persistir pagamentos no PostgreSQL e acelerar uma consulta lenta usando EXPLAIN ANALYZE.
- **Dominado quando:** Escolhe um nível de isolamento e diz qual anomalia ele evita.

### 7. APIs e mensageria

Integrar serviços sem perder nem duplicar operações.

- **Sessões:** 8 · **Pré-requisitos:** 2, 6 · **Mapa:** Fundamentos
- **Notas, em ordem:** REST, Versionamento de API, Retry, Idempotência, Fila e tópico, Kafka, RabbitMQ, Garantias de entrega, Dead letter queue, Outbox.
- **Ligações principais:** Retry → Timeout; Idempotência → Pix; Outbox → Transação e ACID.
- **Projeto:** Chave de idempotência na API e evento de pagamento publicado com outbox.
- **Dominado quando:** Mostra que o sistema aguenta mensagem duplicada e queda no meio do processo.

### 8. Segurança

Proteger APIs e dados contra os ataques mais comuns.

- **Sessões:** 8 · **Pré-requisitos:** 2, 7 · **Mapa:** Fundamentos
- **Notas, em ordem:** Autenticação e autorização, Hash de senha, Criptografia, JWT, OAuth2, mTLS, Gestão de segredos, OWASP Top 10, LGPD.
- **Ligações principais:** Criptografia → TLS; OWASP Top 10 → Prompt injection.
- **Projeto:** Proteger a API com OAuth2 e corrigir falhas plantadas de propósito.
- **Dominado quando:** Aponta as falhas de uma API de exemplo e corrige na ordem do risco.

### 9. Arquitetura, testes e comunicação técnica

Organizar código que aceita mudanças e defender decisões por escrito.

- **Sessões:** 10 · **Pré-requisitos:** 5, 7 · **Mapa:** Fundamentos
- **Notas, em ordem:** Acoplamento e coesão, SOLID, Arquitetura em camadas, Arquitetura hexagonal, DDD, Monólito modular, Microsserviços, Pirâmide de testes, Teste de integração, ADR.
- **Ligações principais:** Microsserviços → Modelo cliente-servidor; ADR → todo trade-off de System Design.
- **Projeto:** Refatorar a API para arquitetura hexagonal, com testes e um ADR.
- **Dominado quando:** Troca o banco parceiro por outro sem tocar na regra de negócio.

### 10. Cloud e observabilidade

Colocar em produção e descobrir problemas antes do cliente.

- **Sessões:** 6 · **Pré-requisitos:** 1, 9 · **Mapa:** Fundamentos
- **Notas, em ordem:** Contêiner, Serviços essenciais da AWS, CI-CD, Logs, Métricas, Tracing distribuído, SLO.
- **Ligações principais:** Métricas → Latência e throughput; Tracing distribuído → Observabilidade de LLM.
- **Projeto:** Pipeline de entrega e painel com latência p99 e taxa de erro.
- **Dominado quando:** Encontra a causa de uma lentidão usando só logs, métricas e traces.

### 11. System Design, resiliência e fintech

Desenhar sistemas distribuídos confiáveis e explicar os trade-offs.

- **Sessões:** 27 · **Pré-requisitos:** 6, 7, 10 · **Mapa:** System Design
- **Notas, em ordem:** Roteiro de System Design, Estimativa de capacidade, Escala vertical e horizontal, Balanceador de carga, Cache, CDN, Particionamento, Sharding, Teorema CAP, Consistência eventual, Lock distribuído, Saga, CQRS, Rate limiting, Circuit breaker, Bulkhead, Backpressure, Caso - Encurtador de URL, Caso - Notificações, Ledger, Partidas dobradas, Pix, Conciliação, Caso - Antifraude.
- **Ligações principais:** Cache → Cache semântico; Rate limiting → Custo e latência de LLM; Caso - Antifraude → Agente de IA.
- **Projeto:** Ledger com partidas dobradas na API de pagamentos, mais um Canvas por caso.
- **Dominado quando:** Conduz um desenho de 45 minutos, com números, falhas e alternativas descartadas.

### 12. IA aplicada

Construir soluções com IA prontas para produção.

- **Sessões:** 22 · **Pré-requisitos:** 0; RAG pede 6 e agentes em produção pedem 7 · **Mapa:** IA aplicada
- **Notas, em ordem:** Token, Janela de contexto, Temperatura e amostragem, Alucinação, Prompt, Saída estruturada, Custo e latência de LLM, Streaming de resposta, Embedding, Banco vetorial, Chunking, RAG, Busca híbrida, Avaliação de LLM, Tool calling, Agente de IA, MCP, Memória de agente, Prompt injection, Guardrails, Cache semântico, Observabilidade de LLM.
- **Ligações principais:** Banco vetorial → Índice, Sharding; Agente de IA → Timeout, Retry, Idempotência; Cache semântico → Cache.
- **Projeto:** Assistente que responde sobre pagamentos: primeiro com RAG, depois como agente que só consulta dados.
- **Dominado quando:** Mede a qualidade com um conjunto de testes e explica custo, latência e riscos.

## Quando avançar

Avance ao cumprir o "Dominado quando" sem consultar. Se travar por mais de duas sessões além do previsto, marque `#duvida` e siga: alguns conceitos só encaixam quando reaparecem em outro contexto.

## Fora do plano

Frontend, Kubernetes avançado, treinamento de modelos do zero e outras linguagens.
