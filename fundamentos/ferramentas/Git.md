---
tags: []
modulo: Ferramentas do dia a dia
ordem: 2
pre_requisitos:
  - "[[Terminal Linux]]"
---

# Git

## Em uma frase
É um sistema que guarda o histórico de versões de um projeto e junta o trabalho de várias pessoas.

## Analogia
São pontos de salvamento de um jogo, cada um com um bilhete dizendo o que mudou.

A comparação falha em um ponto: no Git, a história pode se dividir em caminhos paralelos e se juntar de novo.

## Por que existe
Sem ele, sobram `projeto-final`, `projeto-final-2` e a dúvida sobre quem mudou o quê, quando e por quê.

## Como funciona

```mermaid
flowchart LR
    A[Pasta de trabalho] -->|git add| B[Preparados]
    B -->|git commit| C[Histórico local]
    C -->|git push| D[Repositório remoto]
    D -->|git pull| A
```

- **Commit:** uma foto do projeto inteiro, com autor, data, mensagem e ligação com o commit anterior.
- **Branch:** um nome que aponta para um commit. Por isso, criar uma é quase instantâneo.
- **Merge:** junta dois caminhos. Se ambos mudaram o mesmo trecho, há um **conflito**, e você decide.

O Git roda na sua máquina. O GitHub é um serviço que hospeda repositórios.

## Na prática
Provoque um conflito em uma pasta descartável, **fora deste repositório**:

```bash
mkdir treino-git && cd treino-git
git init -b main
echo "taxa = 1" > config.txt
git add config.txt && git commit -m "feat: define taxa"

git switch -c taxa-nova
echo "taxa = 2" > config.txt
git commit -am "feat: aumenta taxa"

git switch main
echo "taxa = 3" > config.txt
git commit -am "fix: corrige taxa"

git merge taxa-nova
```

O arquivo agora mostra as duas versões:

```text
<<<<<<< HEAD
taxa = 3
=======
taxa = 2
>>>>>>> taxa-nova
```

Edite até sobrar só o conteúdo certo, remova os marcadores e conclua:

```bash
git add config.txt
git commit -m "merge: mantém a taxa correta"
git log --oneline --graph
```

| Situação | Comando |
| --- | --- |
| O que mudou e ainda não preparei? | `git diff` |
| Desistir de um merge em conflito | `git merge --abort` |
| Desfazer um commit já publicado | `git revert <commit>` |
| Achar um commit "perdido" | `git reflog` |

## Erros comuns
- **Escolher um lado do conflito sem ler o outro.** Você pode apagar o trabalho de um colega.
- **Reescrever história já publicada.** Quem baixou a versão antiga fica com outra história. Use `git revert`.
- **Enviar uma senha.** Apagá-la em um novo commit não a tira do histórico: **troque a senha**.
- **Mensagem "ajustes".** Diga o que mudou e, se não for óbvio, por quê.

## Conexões
- [[CI-CD]]: cada envio pode disparar testes e entrega.
- [[Gestão de segredos]]: explica onde guardar o que não pode ir para o Git.
- [[Grafo]]: a história do Git é um, e os commits são os nós.

## Exercício
Repita o conflito acima, mas desista no meio com `git merge --abort`. Confira com `git status` e `cat config.txt` o que voltou.

## Flashcards
#flashcards/ferramentas

O que é uma branch no Git?::Um nome que aponta para um commit.
Quando acontece um conflito de merge?::Quando os dois lados mudaram o mesmo trecho e o Git não sabe qual manter.
Como desfazer um commit já publicado?::Com git revert, que cria um novo commit com a mudança inversa.
Enviei uma senha ao repositório. Basta apagá-la?::Não. Ela continua no histórico; é preciso trocá-la.

## Fontes
- [Pro Git](https://git-scm.com/book/pt-br/v2), livro gratuito, em português
