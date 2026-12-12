# Padrões de Projeto — RangoJá
 
Documentação de cada padrão aplicado: o problema que resolve no RangoJá, as classes
participantes, o diagrama e a alternativa descartada.
 
## Diagrama geral
Esse diagrama será dinâmico, ou seja, a cada entrega, será atualizado conforme a utilização dos padrões aplicados

```mermaid
classDiagram
    class Restaurante {
        -String nome
        -String endereco
        -List~ItemCardapio~ cardapio
        +adicionarItem(ItemCardapio)
    }
 
    class ItemCardapio {
        -String nome
        -String descricao
        -BigDecimal preco
        -CategoriaItem categoria
        -int tempoPreparoMinutos
    }
 
    class CategoriaItem {
        <<enumeration>>
        LANCHE
        PRATO
        BEBIDA
        SOBREMESA
    }
 
    class Cliente {
        -String nome
        -String telefone
        -String endereco
    }
 
    class Entregador {
        -String nome
        -String telefone
        -long codigoRastreamento
    }
 
    class Pedido {
        -String id
        -Cliente cliente
        -Restaurante restaurante
        -List~ItemPedido~ itens
        -Entregador entregador
        +adicionarItem(ItemCardapio, int)
        +calcularSubtotal() BigDecimal
    }
 
    class ItemPedido {
        -ItemCardapio item
        -int quantidade
        -BigDecimal precoUnitario
        +calcularSubtotal() BigDecimal
    }
 
    Restaurante "1" --> "*" ItemCardapio : oferece
    ItemCardapio --> CategoriaItem
    Pedido "*" --> "1" Cliente : feito por
    Pedido "*" --> "1" Restaurante : atendido por
    Pedido "1" *-- "1..*" ItemPedido : contém
    ItemPedido "*" --> "1" ItemCardapio : refere-se a
    Pedido "*" --> "0..1" Entregador : entregue por
```
 
---
 
## 1. Singleton
 [Não implemtando]
### Problema

### Participantes
 
| Classe | Caminho | 
|---|---|
| |  |
 
### Diagrama
 
### Alternativa descartada

 
### Riscos do Singleton e como evitamos a dependência escondida

---
 
## 2. Factory Method
[Não implemtando]
 
### Problema
 
### Participantes
 
| Classe | Caminho | 
|---|---|
| | | 

 
### Diagrama
 
### Alternativa descartada

---
 
## 3. Abstract Factory

### Problema

Cada provedor precisa fornecer componentes compatíveis para processar o pagamento,
validar fraude e gerar o comprovante. O serviço depende apenas das interfaces, enquanto
a fábrica concreta escolhida entrega a família de objetos do PagFácil ou do Banco do Vale.

### Participantes

| Papel | Classe | Caminho |
|---|---|---|
| Cliente | `ServicoPagamento` | `src/br/udesc/ceavi/ppr/projeto/pagamento/ServicoPagamento.java` |
| Fábrica abstrata | `ProvedorPagamento` | `src/br/udesc/ceavi/ppr/projeto/pagamento/ProvedorPagamento.java` |
| Produtos abstratos | `ProcessadorPagamento`, `ValidadorAntifraude`, `GeradorComprovante` | `src/br/udesc/ceavi/ppr/projeto/pagamento/` |
| Fábrica concreta | `PagFacilFactory` | `src/br/udesc/ceavi/ppr/projeto/pagamento/pagFacil/PagFacilFactory.java` |
| Produtos PagFácil | `PagFacilProcessador`, `PagFacilAntifraude`, `PagFacilGeradorComprovante` | `src/br/udesc/ceavi/ppr/projeto/pagamento/pagFacil/` |
| Fábrica concreta | `BancoDoValeFactory` | `src/br/udesc/ceavi/ppr/projeto/pagamento/bancodovale/BancoDoValeFactory.java` |
| Produtos Banco do Vale | `BancoDoValeProcessador`, `BancoDoValeAntifraude`, `BancoDoValeGeradorComprovante` | `src/br/udesc/ceavi/ppr/projeto/pagamento/bancodovale/` |
| Contrato do pedido | `Pagavel` | `src/br/udesc/ceavi/ppr/projeto/pagamento/Pagavel.java` |

O pedido do domínio implementa `Pagavel` com seu identificador e o subtotal definido no
modelo (`Pedido.getId()` e `Pedido.calcularSubtotal()`). Assim, o domínio não precisa
conhecer as classes concretas dos provedores.

### Diagrama

```mermaid
classDiagram
    class ServicoPagamento
    class Pedido {
        -String id
        +getId() String
        +calcularSubtotal() BigDecimal
    }
    class Pagavel {
        <<interface>>
        +getId() String
        +calcularSubtotal() BigDecimal
    }
    class ProvedorPagamento {
        <<interface>>
        +nome() String
        +criarProcessador() ProcessadorPagamento
        +criarGeradorComprovante() GeradorComprovante
        +criarValidadorAntifraude() ValidadorAntifraude
    }
    class ProcessadorPagamento {
        <<interface>>
    }
    class GeradorComprovante {
        <<interface>>
    }
    class ValidadorAntifraude {
        <<interface>>
    }
    class PagFacilFactory
    class BancoDoValeFactory

    ServicoPagamento --> Pagavel
    ServicoPagamento --> ProvedorPagamento
    Pedido ..|> Pagavel
    ProvedorPagamento ..> ProcessadorPagamento : cria
    ProvedorPagamento ..> GeradorComprovante : cria
    ProvedorPagamento ..> ValidadorAntifraude : cria
    PagFacilFactory ..|> ProvedorPagamento
    BancoDoValeFactory ..|> ProvedorPagamento
```

### Alternativa descartada

Uma única classe com condicionais para cada provedor acoplaria o serviço aos detalhes
de autorização, antifraude e formato do comprovante. As fábricas concretas mantêm cada
família compatível e permitem adicionar outro provedor sem alterar o fluxo do serviço.

---
 
