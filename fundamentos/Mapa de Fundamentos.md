---
tags: []
---

# Mapa de Fundamentos

A base de todo o resto. Siga os módulos em ordem. Links apagados são notas ainda não escritas.

Plano completo: [[PLANO-DE-ESTUDO]] · Primeira vez aqui: [[COMO-ESTUDAR]]

## 0. Como estudar

> Usar o cofre e estudar de um jeito que fixa.

Módulo pronto, para uma única sessão.

1. [[Recuperação ativa]]
2. [[Repetição espaçada]]
3. [[Prática deliberada]]
4. [[Intercalação]]

**Projeto:** Criar uma nota própria a partir do modelo e revisá-la no dia seguinte.

**Dominado quando:** Explica por que reler é pior que tentar lembrar.

## 1. Ferramentas do dia a dia

> Trabalhar no terminal, versionar código e rodar serviços localmente.

Módulo pronto.

| Sessão | Estudar |
| --- | --- |
| 1 | [[Terminal Linux]] |
| 2 | [[Git]] |
| 3 | [[Docker básico]] e parte 1 do [[Projeto - Ambiente de pagamentos]] |
| 4 | [[Depuração]] e parte 2 do projeto |

**Projeto:** PostgreSQL da API de pagamentos com Docker Compose e correção de um centavo que some.

**Dominado quando:** Resolve um conflito de merge e encontra um bug com breakpoint, sem ajuda.

## 2. Redes e web

> Entender o caminho de um pedido na rede e onde ele pode falhar.

Módulo pronto. Desenho das ligações: [[Redes e web.canvas|Canvas]]

| Sessão | Estudar |
| --- | --- |
| 1 | [[Modelo cliente-servidor]], [[Endereço IP e porta]] |
| 2 | [[DNS]] |
| 3 | [[TCP]], [[UDP]] |
| 4 | [[HTTP]], [[Códigos de status HTTP]] |
| 5 | [[TLS]] |
| 6 | [[Latência e throughput]], [[Reuso de conexões]] |
| 7 | [[Timeout]], [[Projeto - Cliente de pagamentos]] |
| 8 | Desafios do projeto e [[O que acontece quando você acessa uma URL]] |

**Projeto:** Cliente HTTP contra um banco parceiro falso e lento.

**Dominado quando:** Conta de memória o que acontece ao acessar uma URL e explica por que timeout não é falha.

## 3. Sistema operacional e concorrência

> Entender como programas dividem processador e memória, e o que quebra quando rodam juntos.

1. [[Processo]]
2. [[Thread]]
3. [[Memória virtual]]
4. [[Bloqueante e não bloqueante]]
5. [[Pool de threads]]
6. [[Race condition]]
7. [[Lock]]
8. [[Deadlock]]
9. [[Operação atômica]]

**Projeto:** Provocar e corrigir um saldo errado por débitos simultâneos.

**Dominado quando:** Prevê o resultado de um código concorrente com defeito e propõe duas correções.

## 4. Estruturas de dados e algoritmos

> Escolher a estrutura certa e estimar o custo de uma operação.

1. [[Big O]]
2. [[Array e lista ligada]]
3. [[Hash table]]
4. [[Pilha e fila]]
5. [[Árvore de busca]]
6. [[Heap de prioridade]]
7. [[Busca binária]]
8. [[Ordenação]]
9. [[Grafo]]

**Projeto:** Implementar um cache LRU (Least Recently Used, menos usado recentemente).

**Dominado quando:** Justifica a complexidade da própria solução e resolve problemas médios em cerca de 30 minutos.

## 5. JVM e Spring Boot

> Saber o que acontece por baixo do código Kotlin e do framework.

1. [[Bytecode e JIT]]
2. [[Stack e heap]]
3. [[Garbage collector]]
4. [[Vazamento de memória]]
5. [[Coroutines]]
6. [[Virtual threads]]
7. [[Injeção de dependência]]
8. [[Ciclo de uma requisição no Spring]]
9. [[Transação no Spring]]
10. [[Pool de conexões do banco]]

**Projeto:** API de pagamentos em Spring Boot; provocar um vazamento de memória e achá-lo no heap dump.

**Dominado quando:** Explica por que @Transactional não funciona em uma chamada interna da própria classe.

## 6. Bancos de dados

> Modelar dados, acelerar consultas e manter tudo correto com acesso simultâneo.

1. [[Modelagem relacional]]
2. [[Normalização]]
3. [[Índice]]
4. [[Plano de execução]]
5. [[Transação e ACID]]
6. [[Isolamento de transações]]
7. [[Lock otimista e pessimista]]
8. [[Migração de esquema]]
9. [[Replicação]]
10. [[Relacional ou NoSQL]]

**Projeto:** Persistir pagamentos no PostgreSQL e acelerar uma consulta lenta usando EXPLAIN ANALYZE.

**Dominado quando:** Escolhe um nível de isolamento e diz qual anomalia ele evita.

## 7. APIs e mensageria

> Integrar serviços sem perder nem duplicar operações.

1. [[REST]]
2. [[Versionamento de API]]
3. [[Retry]]
4. [[Idempotência]]
5. [[Fila e tópico]]
6. [[Kafka]]
7. [[RabbitMQ]]
8. [[Garantias de entrega]]
9. [[Dead letter queue]]
10. [[Outbox]]

**Projeto:** Chave de idempotência na API e evento de pagamento publicado com outbox.

**Dominado quando:** Mostra que o sistema aguenta mensagem duplicada e queda no meio do processo.

## 8. Segurança

> Proteger APIs e dados contra os ataques mais comuns.

1. [[Autenticação e autorização]]
2. [[Hash de senha]]
3. [[Criptografia]]
4. [[JWT]]
5. [[OAuth2]]
6. [[mTLS]]
7. [[Gestão de segredos]]
8. [[OWASP Top 10]]
9. [[LGPD]]

**Projeto:** Proteger a API com OAuth2 e corrigir falhas plantadas de propósito.

**Dominado quando:** Aponta as falhas de uma API de exemplo e corrige na ordem do risco.

## 9. Arquitetura, testes e comunicação técnica

> Organizar código que aceita mudanças e defender decisões por escrito.

1. [[Acoplamento e coesão]]
2. [[SOLID]]
3. [[Arquitetura em camadas]]
4. [[Arquitetura hexagonal]]
5. [[DDD]]
6. [[Monólito modular]]
7. [[Microsserviços]]
8. [[Pirâmide de testes]]
9. [[Teste de integração]]
10. [[ADR]]

**Projeto:** Refatorar a API para arquitetura hexagonal, com testes e um ADR.

**Dominado quando:** Troca o banco parceiro por outro sem tocar na regra de negócio.

## 10. Cloud e observabilidade

> Colocar em produção e descobrir problemas antes do cliente.

1. [[Contêiner]]
2. [[Serviços essenciais da AWS]]
3. [[CI-CD]]
4. [[Logs]]
5. [[Métricas]]
6. [[Tracing distribuído]]
7. [[SLO]]

**Projeto:** Pipeline de entrega e painel com latência p99 e taxa de erro.

**Dominado quando:** Encontra a causa de uma lentidão usando só logs, métricas e traces.
