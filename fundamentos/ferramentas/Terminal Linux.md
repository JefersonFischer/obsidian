---
tags: []
modulo: Ferramentas do dia a dia
ordem: 1
pre_requisitos: []
---

# Terminal Linux

## Em uma frase
É controlar o computador escrevendo comandos, em vez de clicar.

## Analogia
Clicar é apontar para o prato no cardápio. O terminal é conversar com a cozinha: exige conhecer a língua, mas permite pedidos que o cardápio não tem.

## Por que existe
Servidores e contêineres normalmente não têm tela gráfica. E comandos podem ser combinados, repetidos e automatizados.

## Como funciona

| Comando | O que faz |
| --- | --- |
| `pwd`, `ls -la`, `cd pasta` | onde estou, o que há aqui, mudar de pasta |
| `cat`, `less`, `tail -f` | ler tudo, ler aos poucos, acompanhar o final |
| `grep texto arquivo` | procurar um texto |
| `ps aux`, `kill PID` | ver processos, pedir para um encerrar |
| `man comando` | ler o manual |

Três ideias explicam quase tudo:

- **Pipe (`|`):** a saída de um comando vira a entrada do próximo.
- **Redirecionamento:** `>` grava em um arquivo e apaga o anterior; `>>` acrescenta no fim.
- **Código de saída:** `0` significa sucesso; qualquer outro valor, falha. Ferramentas de automação dependem disso.

## Na prática
Quais erros mais aparecem em um log? No Linux, no macOS ou no **Git Bash** do Windows:

```bash
printf 'ERRO timeout\nINFO ok\nERRO timeout\nERRO conexao\n' > app.log
grep ERRO app.log | sort | uniq -c | sort -rn
```

```text
      2 ERRO timeout
      1 ERRO conexao
```

Leia da esquerda para a direita: filtra os erros, junta os iguais, conta e ordena do maior para o menor. Apague o arquivo depois com `rm app.log`.

## Erros comuns
- **Rodar `rm -rf` sem conferir o caminho.** Não há lixeira. Faça `ls` do mesmo caminho antes.
- **Usar `>` querendo `>>`.** O conteúdo anterior some.
- **Começar pelo `kill -9`.** O programa não tem chance de terminar o que fazia. Tente `kill` primeiro.
- **Colar comandos da internet sem entender.** Leia antes, ainda mais com `sudo`.

## Conexões
- [[Git]] e [[Docker básico]]: são usados pelo terminal.
- [[Processo]]: é o que `ps` lista e `kill` encerra.
- [[Logs]]: em produção, a busca muda de ferramenta, mas o raciocínio é o mesmo.

## Exercício
Descubra quantos arquivos `.md` existem neste repositório, com um único comando.

> [!success]- Uma resposta
> `find . -name '*.md' | wc -l`

## Flashcards
#flashcards/ferramentas

O que o pipe faz?::Envia a saída de um comando para a entrada do próximo.
Qual a diferença entre > e >>?::O primeiro substitui o arquivo; o segundo acrescenta no fim.
O que significa código de saída 0?::Sucesso. Qualquer outro valor indica falha.

## Fontes
- [Ubuntu: linha de comando para iniciantes](https://ubuntu.com/tutorials/command-line-for-beginners), em inglês
