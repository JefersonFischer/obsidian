# Estudos

Cofre do [Obsidian](https://obsidian.md) para estudar, conectar e relembrar conceitos de desenvolvimento de software. No lugar de um caderno linear, cada conceito vira uma nota curta ligada a outras, e o conjunto forma um mapa mental navegável.

Ele também é um manual para desenvolvedores backend: cada conceito é explicado do zero, com analogia, exemplo em Kotlin e exercício.

**Comece por [como estudar por este projeto](COMO-ESTUDAR.md)**, um mapa de 5 minutos. O detalhe de cada módulo está no [plano de estudo](PLANO-DE-ESTUDO.md).

| Trilha | Foco | Momento atual |
| --- | --- | --- |
| **Fundamentos** | Redes, concorrência, dados, segurança, arquitetura | Módulos 0, 1 e 2 prontos |
| **System Design** | Escalabilidade, resiliência, casos de fintech | A escrever |
| **IA aplicada ao desenvolvimento** | Formação em IA do Rodrigo Branas | Módulo Fundamentos das LLMs |

As trilhas ficam no mesmo cofre para que os assuntos possam se cruzar. Por exemplo, a janela de contexto de uma LLM (*Large Language Model*, modelo de linguagem de grande porte) leva a custo e latência, que levam a cache.

## Estrutura

As pastas são criadas conforme as primeiras notas surgem.

```text
obsidian/
├── fundamentos/     Base do backend, uma pasta por módulo
├── ia/              Conceitos de IA e notas do curso
├── system-design/   Conceitos de arquitetura e sistemas
├── threads/         Linhas de raciocínio que cruzam as trilhas
├── mapas/           Mapas visuais em Canvas
├── templates/       Modelos de nota
├── src/             Código dos exemplos, em Kotlin
├── pom.xml          Configuração do Maven
└── compose.yaml     Banco de dados local, com Docker
```

A pasta indica a origem do assunto. Quem conecta as ideias são os links. Cada trilha tem um mapa com a ordem das notas, como `fundamentos/Mapa de Fundamentos.md`.

## Modelo de nota

Cada nota trata de **um conceito**, e o nome do arquivo é o próprio conceito (`Timeout.md`). Use o modelo em `templates/Conceito.md`:

| Seção | Para que serve |
| --- | --- |
| Em uma frase | Definição curta |
| Analogia | Ligar o conceito a algo conhecido |
| Por que existe | O problema antes da solução |
| Como funciona | A explicação, do simples ao complexo |
| Na prática | Código pequeno, que roda |
| Erros comuns | O que costuma dar errado |
| Conexões | Ligações com outras notas |
| Exercício | Praticar sem consultar |
| Flashcards | Revisão espaçada, no formato `Pergunta::Resposta` |
| Fontes | Onde se aprofundar |

Em **Conexões**, explique por que as notas se ligam. Um link pode apontar para uma nota que ainda não existe: ele marca um próximo assunto a estudar.

Uma nota em `threads/` parte de uma pergunta, como "Como reduzir o custo de uma aplicação com LLM?", e percorre os conceitos das trilhas até uma conclusão.

## Tags

As tags mostram o quanto o conceito está firme. Use uma por nota e troque conforme avançar. Nota sem tag ainda não foi estudada.

| Tag | Quando usar |
| --- | --- |
| `#duvida` | Ainda não entendi ou falta uma resposta |
| `#revisar` | Entendi, mas preciso fixar |
| `#dominado` | Consigo explicar sem consultar |

## Fluxo de estudo

1. **Capturar:** durante a aula, anote os conceitos principais, sem transcrever.
2. **Escrever:** depois da aula, crie uma nota por conceito a partir do modelo.
3. **Conectar:** ligue cada nota a pelo menos uma outra, de preferência também de outra trilha.
4. **Mapear:** ao fechar um módulo, monte um Canvas em `mapas/`.
5. **Revisar:** responda aos flashcards e ao exercício antes de reler e atualize a tag.

Para recapitular um assunto, abra o mapa do módulo, siga os links ou busque por `tag:#duvida` e `tag:#revisar`.

## Rodar os exemplos

Tudo roda pelo terminal, na raiz do repositório, sem outra IDE. Você precisa do Maven 3.9 e de um JDK 25 (*Java Development Kit*, kit de desenvolvimento Java) instalados. O projeto localiza o JDK 25 mesmo que o seu Java padrão seja outro.

```bash
mvn -q                               # lista os exemplos
mvn -q "-Dexemplo=redes.Timeout"     # roda um deles
```

As aspas são necessárias no PowerShell. Cada nota traz o comando do seu exemplo.

## Configuração

1. Clone o repositório:

   ```bash
   git clone git@github.com:JefersonFischer/obsidian.git
   ```

2. No Obsidian, escolha **Abrir pasta como cofre** e selecione a pasta clonada.
3. Em **Configurações → Plugins da comunidade**, instale e ative:
   - **Obsidian Git** (pode aparecer apenas como *Git*): versiona e sincroniza as notas com o GitHub.
   - **Spaced Repetition**: agenda as revisões. Nas opções do plugin, defina `#revisar` como tag de notas para revisão. Os flashcards usam a tag `#flashcards`, padrão do plugin.
4. Em **Plugins nativos**, ative **Modelos** e aponte para a pasta `templates/`.
