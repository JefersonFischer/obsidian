# Estudos

Cofre do [Obsidian](https://obsidian.md) para estudar, conectar e relembrar conceitos de desenvolvimento de software. No lugar de um caderno linear, cada conceito vira uma nota curta ligada a outras, e o conjunto forma um mapa mental navegável.

O cofre reúne dois estudos que se complementam:

| Estudo | Foco | Momento atual |
| --- | --- | --- |
| **IA aplicada ao desenvolvimento** | Formação em IA do Rodrigo Brans | Módulo Fundamentos das LLMs |
| **System Design** | Arquitetura, escalabilidade e trade-offs | Em paralelo, ligado aos temas de IA |

Os dois ficam no mesmo cofre para que os assuntos possam se cruzar. Por exemplo, a janela de contexto de uma LLM leva a custo e latência, que levam a cache.

## Estrutura

As pastas são criadas conforme as primeiras notas surgem.

```text
obsidian/
├── ia/              Conceitos de IA e notas do curso
├── system-design/   Conceitos de arquitetura e sistemas
├── threads/         Linhas de raciocínio que cruzam os dois estudos
├── mapas/           Mapas visuais em Canvas
└── templates/       Modelos de nota
```

A pasta indica a origem do assunto. Quem conecta as ideias são os links.

## Modelo de nota

Cada nota trata de **um conceito**, escrito com as próprias palavras, e o nome do arquivo é o próprio conceito (`Janela de contexto.md`).

```markdown
---
tags:
  - revisar
origem: Formação em IA, Fundamentos das LLMs
---

# Janela de contexto

## Em uma frase
Quantidade máxima de tokens que o modelo considera de uma vez.

## Como funciona
Entrada e resposta dividem o mesmo limite, medido em [[Token|tokens]].

## Na prática
Em conversas longas, é preciso resumir ou selecionar o que enviar.

## Conexões
- [[Cache]]: reaproveitar partes repetidas reduz custo e latência.

## Pergunta de revisão
O que acontece quando a conversa ultrapassa a janela de contexto?
```

Em **Conexões**, explique por que as notas se ligam. Um link pode apontar para uma nota que ainda não existe: ele marca um próximo assunto a estudar.

Uma nota em `threads/` parte de uma pergunta, como "Como reduzir o custo de uma aplicação com LLM?", e percorre os conceitos dos dois estudos até uma conclusão.

## Tags

As tags mostram o quanto o conceito está firme. Use uma por nota e troque conforme avançar.

| Tag | Quando usar |
| --- | --- |
| `#duvida` | Ainda não entendi ou falta uma resposta |
| `#revisar` | Entendi, mas preciso fixar |
| `#dominado` | Consigo explicar sem consultar |

## Fluxo de estudo

1. **Capturar:** durante a aula, anote os conceitos principais, sem transcrever.
2. **Escrever:** depois da aula, crie uma nota por conceito a partir do modelo.
3. **Conectar:** ligue cada nota a pelo menos uma outra, de preferência também do outro estudo.
4. **Mapear:** ao fechar um módulo, monte um Canvas em `mapas/`.
5. **Revisar:** responda à pergunta da nota antes de reler e atualize a tag.

Para recapitular um assunto, abra o mapa do módulo, siga os links ou busque por `tag:#duvida` e `tag:#revisar`.

## Configuração

1. Clone o repositório:

   ```bash
   git clone git@github.com:JefersonFischer/obsidian.git
   ```

2. No Obsidian, escolha **Abrir pasta como cofre** e selecione a pasta clonada.
3. Em **Configurações → Plugins da comunidade**, instale e ative:
   - **Obsidian Git** (pode aparecer apenas como *Git*): versiona e sincroniza as notas com o GitHub.
   - **Spaced Repetition**: agenda as revisões. Nas opções do plugin, defina `#revisar` como tag de notas para revisão.
4. Em **Plugins nativos**, ative **Modelos** e aponte para a pasta `templates/`.
