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
        -Categoria categoria
        -int minutosPreparo
    }
 
    class CategoriaItem {
        <<enumeration>>
        LANCHE
        PIZZA
        DOCE
        BEBIDA
        PRATO_FEITO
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
[Não implemtando]
 
### Problema
 
### Participantes
 
| Classe | Caminho |
|---|---|
| | |
 
### Diagrama
 
### Alternativa descartada

---
 