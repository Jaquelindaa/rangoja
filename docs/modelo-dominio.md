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
        -String nome
        -String descricao
        -BigDecimal preco
        -Categoria categoria
        -int minutosPreparo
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

    class RestauranteRepository {
        -Map~Long, Restaurante~ restaurantes
        +salvar(Restaurante)
        +buscarPorId(long) Optional~Restaurante~
        +listar() List~Restaurante~
    }

    Restaurante "1" --> "*" ItemCardapio : oferece
    ItemCardapio --> Categoria
    RestauranteRepository "1" o-- "*" Restaurante
    Pedido "*" --> "1" Restaurante : atendido por
    Pedido "1" *-- "1..*" ItemPedido : contém
    ItemPedido "*" --> "1" ItemCardapio : refere-se a
    Pedido "*" --> "1" Cliente : feito por
    Pedido "*" --> "0..1" Entregador : entregue por

    note for Cliente "Previsto para E2/E3"
    note for Entregador "Previsto para E2/E3 (GeoTrack)"
```

## Decisões de modelagem

- **ItemPedido** existe porque a quantidade não pertence nem ao pedido nem ao item do
  cardápio, e sim à ligação entre os dois. Ele também guarda o `precoUnitario` no momento
  da compra, para que uma mudança de preço no cardápio não altere pedidos já feitos.
- **Composição (`*--`) entre Pedido e ItemPedido**: um ItemPedido não existe sem o seu pedido.
- **Um pedido pertence a um único restaurante**, como nos aplicativos reais: cada
  restaurante prepara e despacha o seu pedido.
- **Entregador é 0..1**: pedidos de balcão não têm entrega (RF04).
- **Categoria é um enum** para impedir categorias inconsistentes ("Lanche", "lanche", "LANCHES").
- **RestauranteRepository** isola o armazenamento em memória (RF01): quem usa só enxerga
  `salvar`, `buscarPorId` e `listar`.
- **`adicionarItem(ItemCardapio)`** recebe o item já montado, o que facilita o Builder da E2
  (RF06), que monta o item e apenas o entrega ao restaurante.
- **Valores monetários em BigDecimal** (ver [README](../README.md)).
- **`codigoRastreamento` (long)** no Entregador antecipa a integração com o GeoTrack (E2),
  que identifica entregadores por código numérico.
 