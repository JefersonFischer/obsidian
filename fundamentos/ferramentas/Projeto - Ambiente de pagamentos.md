---
tags: []
modulo: Ferramentas do dia a dia
ordem: 5
pre_requisitos:
  - "[[Git]]"
  - "[[Docker básico]]"
  - "[[Depuração]]"
---

# Projeto - Ambiente de pagamentos

Prepara o banco de dados que a API (*Application Programming Interface*, interface de programação de aplicações) de pagamentos vai usar nos próximos módulos.

## Parte 1: os dados sobrevivem?
**Antes de rodar, escreva sua previsão:** a tabela existirá depois do `down`? E depois do `down -v`?

Dentro da pasta `exemplos/`, com o Docker aberto:

```bash
docker compose up -d --wait
docker compose exec banco psql -U estudos -d pagamentos -c "create table pagamento (id int primary key, centavos bigint not null)"
docker compose exec banco psql -U estudos -d pagamentos -c "insert into pagamento values (1, 50000)"

docker compose down
docker compose up -d --wait
docker compose exec banco psql -U estudos -d pagamentos -c "select * from pagamento"
```

> [!success]- Resultado esperado
> A linha `1 | 50000` continua lá: o contêiner foi removido, mas o volume não.

Agora repita a segunda parte com `docker compose down -v`. Ele **apaga os dados** deste ambiente de estudo.

> [!success]- Resultado esperado
> `ERROR: relation "pagamento" does not exist`

O dinheiro é guardado em centavos, como número inteiro, porque números como `double` não representam 0,10 com exatidão.

## Parte 2: um centavo sumiu
Faça o exercício da nota [[Depuração]] em uma branch própria:

1. `git switch -c corrige-parcelas`
2. Ache a causa com o `jdb` e corrija.
3. Faça um commit que explique **por que** o centavo sumia.

## Como saber que terminei
- [ ] Expliquei a diferença entre `down` e `down -v` sem consultar.
- [ ] A soma das parcelas bate com o total em qualquer divisão.
- [ ] Resolvi o conflito da nota [[Git]] sem ajuda.
