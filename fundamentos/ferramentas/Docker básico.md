---
tags: []
modulo: Ferramentas do dia a dia
ordem: 3
pre_requisitos:
  - "[[Terminal Linux]]"
---

# Docker básico

## Em uma frase
É uma ferramenta que empacota um programa com tudo de que ele precisa e o executa isolado do resto da máquina.

## Analogia
A imagem é a receita; o contêiner é o bolo pronto. Da mesma receita saem vários bolos, e jogar um fora não estraga a receita.

## Por que existe
"Na minha máquina funciona." Versões e configurações diferentes quebram programas. Com o Docker, todos rodam o mesmo pacote, e remover não deixa restos espalhados.

## Como funciona

| Conceito | O que é |
| --- | --- |
| Imagem | pacote pronto, que não muda |
| Contêiner | uma imagem em execução |
| Volume | dados que sobrevivem ao contêiner |
| Porta publicada | ligação entre a sua máquina e o contêiner |
| Docker Compose | descreve um ou mais serviços em um arquivo |

## Na prática
O arquivo `compose.yaml`, na raiz deste repositório, sobe um PostgreSQL:

```yaml
name: estudos

services:
  banco:
    image: postgres:17
    environment:
      POSTGRES_USER: estudos
      POSTGRES_PASSWORD: estudos   # só para estudo local
      POSTGRES_DB: pagamentos
    ports:
      - "127.0.0.1:5432:5432"      # acessível só pela sua máquina
    volumes:
      - dados:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U estudos -d pagamentos"]
      interval: 2s
      timeout: 3s
      retries: 20

volumes:
  dados:
```

Com o Docker aberto, na raiz do repositório:

```bash
docker compose up -d --wait
docker compose exec banco psql -U estudos -d pagamentos -c "select 1"
docker compose logs banco
docker compose down
```

| Comando | Contêiner | Dados |
| --- | --- | --- |
| `docker compose stop` | parado | mantidos |
| `docker compose down` | removido | mantidos |
| `docker compose down -v` | removido | **apagados** |

## Erros comuns
- **Guardar dados sem volume.** Eles somem quando o contêiner é removido.
- **Usar a versão `latest`.** Um dia ela muda e quebra o projeto. Fixe a versão.
- **Achar que `up` significa pronto.** O contêiner inicia antes de o banco aceitar conexões; por isso o `healthcheck` e o `--wait`.
- **"port is already allocated".** Outro programa usa a porta. Veja [[Endereço IP e porta]].

## Conexões
- [[Contêiner]]: explica como o isolamento funciona por dentro.
- [[Endereço IP e porta]]: ajuda a entender portas e o `localhost` do contêiner.
- [[Transação e ACID]]: usará este mesmo PostgreSQL.

## Exercício
Antes de testar, responda: se você criar uma tabela, rodar `docker compose down` e subir de novo, ela ainda existe? O [[Projeto - Ambiente de pagamentos]] confirma.

## Flashcards
#flashcards/ferramentas

Qual a diferença entre imagem e contêiner?::Imagem é o pacote pronto; contêiner é a imagem em execução.
Para que serve um volume?::Para manter os dados depois que o contêiner é removido.
O que faz docker compose down -v?::Remove os contêineres e também apaga os volumes, com os dados.

## Fontes
- [Docker: primeiros passos](https://docs.docker.com/get-started/), em inglês
- [Docker Compose](https://docs.docker.com/compose/), em inglês
