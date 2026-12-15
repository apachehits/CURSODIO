# Sistema de Pedidos - Design Patterns em Java

Projeto final do curso **Java com IA do Itaú**.  
Desafio de consolidar Padrões de Projeto num exemplo real e simples de entender.

Feito por **Apache Hits** (Osvaldo).

## O que o sistema faz

Um pedido passa por uma corrente de validações. Se falhar em uma etapa, ele para na hora.  
Se passar em todas, vai para o pagamento.

**Fluxo:**  
Cliente → Estoque → Desconto → Pagamento

## Padrões usados

### 1. Chain of Responsibility (padrão principal)
Cada validação é um `Handler` na corrente.

- `ValidarClienteHandler`: cliente não pode ser vazio
- `ValidarEstoqueHandler`: quantidade pedida não pode ser maior que o estoque
- `AplicarDescontoHandler`: 10% acima de R$ 500, 5% acima de R$ 200
- `ProcessarPagamentoHandler`: chama a estratégia de pagamento

Para adicionar uma nova validação, basta criar um novo Handler e encaixar na corrente.  
Não precisa mexer nos handlers que já existem.

### 2. Strategy
Forma de pagamento é trocável sem mudar o pedido.

- `PagamentoPix`
- `PagamentoCartao`
- `PagamentoBoleto`

Interface: `PagamentoStrategy`

### 3. Builder
Montagem do pedido de forma legível e sem construtor gigante.

```java
Pedido pedido = new Pedido.Builder()
    .comCliente("Osvaldo")
    .adicionarItem(new Item("Camiseta", 150, 2, 10))
    .comFormaPagamento(new PagamentoPix())
    .build();
```

### 4. Factory
`CorrentePedidoFactory.criar()` monta a corrente pronta.  
O `PedidoService` não sabe como a corrente é montada por dentro, só usa.

## SOLID aplicado

- **SRP**: cada Handler faz uma coisa só.
- **OCP**: nova validação = novo Handler, sem alterar os antigos.
- **DIP**: `PedidoService` depende da abstração `Handler` e da interface `PagamentoStrategy`, não das implementações.
- **ISP**: `PagamentoStrategy` tem só o que o pagamento precisa: `pagar()` e `nome()`.

## Como rodar

Java 11+ sem nenhuma dependência externa.

### Com Maven (recomendado)

```bash
mvn compile exec:java
```

### Sem Maven (javac direto)

Na raiz do projeto:

```bash
javac -d out $(find src -name "*.java")
java -cp out com.apachehits.pedidos.Main
```

No Windows (PowerShell):

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java -Path src).FullName
java -cp out com.apachehits.pedidos.Main
```

Ou abra a pasta no IntelliJ / VS Code e rode o `Main.java`.

## Cenários testados no Main

1. **Aprovado com desconto**: total R$ 600, desconto 10%, Pix
2. **Reprovado**: cliente vazio
3. **Reprovado**: estoque insuficiente (pede 10, tem 2)
4. **Aprovado sem desconto**: total R$ 60, Cartão

## Como evoluir

Ideias pra deixar ainda mais com a cara do Apache Hits:

- Adicionar `ValidarCupomHandler`
- Adicionar `PagamentoStrategy` para `PagamentoDebito`
- Trocar `System.out.println` por log
- Criar testes com JUnit para cada Handler
