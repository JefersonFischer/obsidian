# Como estudar por este projeto

Comece por aqui. Em 5 minutos, você saberá por onde ir, o que fazer em cada sessão e como saber se aprendeu.

## 1. Escolha sua entrada

```mermaid
flowchart TD
    I([Cheguei agora]) --> P{Já trabalha com backend?}
    P -->|Não| A[Módulo 0 e siga a ordem]
    P -->|Sim| B[Leia o 'Dominado quando' do módulo]
    B --> C{Faço isso sem consultar?}
    C -->|Sim| D[Pule para o próximo módulo]
    C -->|Não| E[Estude só as notas que faltam]
    E --> D
    D --> B
```

O "Dominado quando" de cada módulo está no [plano de estudo](PLANO-DE-ESTUDO.md).

## 2. Veja o caminho

As setas mostram o que estudar antes. IA aplicada anda em paralelo desde o começo.

```mermaid
flowchart TD
    M0[0 · Como estudar] --> M1[1 · Ferramentas]
    M1 --> M2[2 · Redes e web]
    M2 --> M3[3 · Sistema operacional e concorrência]
    M1 --> M4[4 · Estruturas de dados]
    M3 --> M5[5 · JVM e Spring Boot]
    M4 --> M5
    M3 --> M6[6 · Bancos de dados]
    M4 --> M6
    M6 --> M7[7 · APIs e mensageria]
    M2 --> M7
    M7 --> M8[8 · Segurança]
    M5 --> M9[9 · Arquitetura e testes]
    M7 --> M9
    M9 --> M10[10 · Cloud e observabilidade]
    M10 --> M11[11 · System Design e fintech]
    M0 --> M12[12 · IA aplicada]
    M6 -.->|RAG| M12
    M7 -.->|agentes em produção| M12
    classDef pronto fill:#2e7d32,color:#ffffff,stroke:#1b5e20
    class M0,M1,M2 pronto
```

Em verde, os módulos já escritos. JVM é *Java Virtual Machine* (máquina virtual Java); API, *Application Programming Interface* (interface de programação de aplicações); RAG, *Retrieval-Augmented Generation* (geração apoiada por busca).

| Trilha | Mapa com as notas em ordem |
| --- | --- |
| Fundamentos, módulos 0 a 10 | [Mapa de Fundamentos](fundamentos/Mapa%20de%20Fundamentos.md) |
| System Design, módulo 11 | [Mapa de System Design](system-design/Mapa%20de%20System%20Design.md) |
| IA aplicada, módulo 12 | [Mapa de IA aplicada](ia/Mapa%20de%20IA%20aplicada.md) |

## 3. Siga o ciclo em cada sessão

```mermaid
flowchart LR
    R[Revisar<br/>10 min] --> L[Ler e rodar<br/>30 min]
    L --> F[Praticar sem olhar<br/>15 min]
    F --> T[Marcar a tag<br/>5 min]
    T -.->|próxima sessão| R
```

1. **Revisar:** responda aos flashcards do dia antes de ver a resposta.
2. **Ler e rodar:** leia uma ou duas notas. Antes de rodar o exemplo, **escreva o que acha que vai aparecer**.
3. **Praticar:** feche a nota e faça o exercício. Só depois confira.
4. **Marcar:** coloque uma tag na nota, conforme a tabela abaixo.

## 4. Meça pelo que você consegue explicar

| Consigo... | Tag | Próximo passo |
| --- | --- | --- |
| Ainda não entendi | `duvida` | Anote a pergunta exata e volte em outra sessão |
| Entendi, mas preciso consultar | `revisar` | Continue nos flashcards |
| Explico sem consultar | `dominado` | Avance |

A tag vai no topo da nota, em `tags`. Nota sem tag ainda não foi estudada.

## 5. Sua primeira sessão

- [ ] Abra o projeto no Obsidian e instale os plugins ([passo a passo](README.md#configuração)).
- [ ] Leia [Recuperação ativa](fundamentos/como-estudar/Recupera%C3%A7%C3%A3o%20ativa.md) e [Repetição espaçada](fundamentos/como-estudar/Repeti%C3%A7%C3%A3o%20espa%C3%A7ada.md).
- [ ] Leia [Prática deliberada](fundamentos/como-estudar/Pr%C3%A1tica%20deliberada.md) e [Intercalação](fundamentos/como-estudar/Intercala%C3%A7%C3%A3o.md).
- [ ] Crie uma nota sua a partir de `templates/Conceito.md` e reveja-a amanhã.

Para rodar código, veja [Rodar os exemplos](README.md#rodar-os-exemplos).

## Se travar

| Problema | O que fazer |
| --- | --- |
| Não entendi a nota | Leia antes as notas de `pre_requisitos`, no topo dela |
| O link não abre no GitHub | Links entre colchetes duplos só funcionam no Obsidian |
| O link está apagado no Obsidian | A nota ainda não foi escrita; siga adiante |
| Travei por mais de duas sessões | Marque `duvida` e continue |
| Fiquei dias sem estudar | Faça 10 minutos de flashcards e retome de onde parou |
