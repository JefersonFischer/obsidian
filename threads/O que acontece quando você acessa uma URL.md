---
tags: []
modulo: Redes e web
---

# O que acontece quando você acessa uma URL

Pergunta clássica de entrevista, e um ótimo teste para o módulo. **Tente responder em voz alta antes de ler.**

Você digita `https://loja.example/pedidos/42` e aperta Enter:

1. **Separar o endereço.** O protocolo é `https`, o nome é `loja.example` e o caminho é `/pedidos/42`. Sem porta indicada, vale a 443 ([[Endereço IP e porta]]).
2. **Descobrir o IP.** O navegador olha os caches e, se preciso, consulta o [[DNS]].
3. **Abrir a conexão.** Handshake do [[TCP]]: uma ida e volta.
4. **Proteger a conexão.** Handshake do [[TLS]] e conferência do certificado: mais uma ida e volta.
5. **Enviar o pedido.** `GET /pedidos/42`, em [[HTTP]].
6. **Processar.** O pedido costuma passar por um [[Balanceador de carga]], chegar à aplicação e consultar o [[Cache]] ou o banco de dados.
7. **Responder.** Volta um dos [[Códigos de status HTTP]], com cabeçalhos e corpo.
8. **Mostrar.** O navegador monta a página e busca imagens e scripts com o [[Reuso de conexões]].

## Onde pode falhar

| Etapa | Sintoma | O servidor processou? |
| --- | --- | --- |
| DNS | `UnknownHostException` | não |
| TCP | `Connection refused`, *connect timeout* | não |
| TLS | erro de certificado | não |
| Processamento | 5xx | talvez |
| Resposta | *read timeout*, `Connection reset` | **não dá para saber** |

## Conclusão
Até a conexão ficar pronta, um erro significa que nada foi processado. Depois que o pedido sai, a certeza acaba. Essa fronteira explica por que existem [[Timeout]], [[Retry]] e [[Idempotência]].

## E se fosse um pedido a uma IA?
As etapas são as mesmas. Muda a 6, que passa de milissegundos para segundos. Por isso surgem [[Streaming de resposta]], limites de tempo próprios e [[Cache]] de respostas.
