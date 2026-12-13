# Modelo de Domínio — RangoJá (esboço inicial)

Esboço das classes centrais do domínio, antes da aplicação dos padrões de projeto (modificar a cada entrega)

```mermaid
classDiagram
    class Restaurante {
        -long id
        -String nome
        -String endereco
        -List~ItemCardapio~ cardapio
        +adicionarItem(ItemCardapio)
        +getCardapio() List~ItemCardapio~
    }

    class ItemCardapio {
        <<record>>
        nome
        descricao
        preco
        categoria
        minutosPreparo
    }

    class Categoria {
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

    class RestauranteRepository {
        +salvar(Restaurante)
        +buscarPorId(long) Optional~Restaurante~
        +listar() List~Restaurante~
    }

    class Pedido {
        <<abstract>>
        -String id
        -BigDecimal taxaServico
        +adicionarItem(ItemCardapio, int)
        +calcularSubtotal() BigDecimal
        +calcularTotal() BigDecimal
    }

    class PedidoAplicativo
    class PedidoBalcao
    class PedidoTelefone
    class ItemPedido {
        -int quantidade
        -BigDecimal precoUnitario
        +calcularSubtotal() BigDecimal
    }

    Restaurante "1" --> "*" ItemCardapio: oferece
    ItemCardapio --> Categoria
    RestauranteRepository "1" o-- "*" Restaurante
    Pedido "*" --> "1" Restaurante: atendido por
    Pedido "1" *-- "1..*" ItemPedido : contém
    ItemPedido "*" --> "1" ItemCardapio: refere-se a
    PedidoAplicativo --|> Pedido
    PedidoBalcao --|> Pedido
    PedidoTelefone --|> Pedido
    Pedido "*" --> "1" Cliente: feito por
    Pedido "*" --> "0..1" Entregador: entregue por
    
    note for Cliente "Previsto para E2/E3"
    note for Entregador "Previsto para E2/E3 (GeoTrack)"
```

## Decisões de modelagem

- **ItemPedido** guarda a quantidade e o `precoUnitario` no momento da compra, para que uma mudança
  de preço no cardápio não altere pedidos já feitos.
- **Composição (`*--`) entre Pedido e ItemPedido:** um ItemPedido não existe sem o seu pedido.
- **Um pedido pertence a um único restaurante** e só aceita itens do cardápio dele.
- **Pedido é abstrato** e tem uma subclasse por canal de venda (RF04): o balcão não tem entrega e o
  telefone cobra taxa de atendimento.
- **Categoria é um enum** para impedir categorias inconsistentes ("Lanche", "lanche", "LANCHES").
- **Cliente e Entregador** (E2 e notificações na E3).
- **Valores monetários em BigDecimal**, com duas casas e arredondamento `HALF_UP` (ver [README](../README.md)).
