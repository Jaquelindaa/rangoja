# Padrões de Projeto — RangoJá
 
Documentação de cada padrão aplicado: o problema que resolve no RangoJá, as classes
participantes, o diagrama e a alternativa descartada.
 
## Diagrama geral
O diagrama de classes do domínio está em [modelo-dominio.md](modelo-dominio.md) e é 
atualizado a cada entrega, conforme os padrões são aplicados. Nesta página, cada padrão
traz o diagrama das suas classes participantes.
---
## 1. Singleton
**Status:** Implementado (E1)

### Problema
O RangoJá precisa de duas coisas únicas em todo o sistema (RF03): as **configurações globais** (taxa de serviço, taxa de atendimento por telefone e raio máximo de entrega) e o **gerador de
identificadores** dos pedidos. Se cada parte do sistema criasse o seu próprio gerador, dois
pedidos poderiam receber o mesmo `PED-000001`. Se cada parte tivesse a sua própria
configuração, o aplicativo poderia cobrar uma taxa de serviço e o balcão outra.

### Participantes
| Classe | Papel no padrão | Caminho |
|---|---|---|
| `ConfiguracaoGlobal` | Singleton | `src/br/udesc/ceavi/ppr/projeto/config/ConfiguracaoGlobal.java` |
| `GeradorIdPedido` | Singleton | `src/br/udesc/ceavi/ppr/projeto/config/GeradorIdPedido.java` |
| `ConfiguracaoSistema` | Interface de leitura da configuração | `src/br/udesc/ceavi/ppr/projeto/config/ConfiguracaoSistema.java` |
| `GeradorId` | Interface do gerador | `src/br/udesc/ceavi/ppr/projeto/config/GeradorId.java` |
| `CriadorPedido` | Cliente: recebe as duas por construtor | `src/br/udesc/ceavi/ppr/projeto/pedido/criacao/CriadorPedido.java` |
| `DemoPedido` | Único lugar que chama `getInstance()` | `src/br/udesc/ceavi/ppr/projeto/demo/DemoPedido.java` |
 
### Diagrama
```mermaid
classDiagram
    class ConfiguracaoSistema {
        <<interface>>
        +getTaxaServico() BigDecimal
        +getTaxaAtendimentoTelefone() BigDecimal
        +getRaioMaximoEntregaKm() int
    }
    class ConfiguracaoGlobal {
        -ConfiguracaoGlobal INSTANCIA$
        -ConfiguracaoGlobal()
        +getInstance()$ ConfiguracaoGlobal
    }
    class GeradorId {
        <<interface>>
        +proximoId() String
    }
    class GeradorIdPedido {
        -GeradorIdPedido INSTANCIA$
        -AtomicLong contador
        -GeradorIdPedido()
        +getInstance()$ GeradorIdPedido
    }
    class CriadorPedido {
        <<abstract>>
        -GeradorId geradorId
        -ConfiguracaoSistema configuracao
    }
    ConfiguracaoGlobal ..|> ConfiguracaoSistema
    GeradorIdPedido ..|> GeradorId
    CriadorPedido --> ConfiguracaoSistema : recebe pelo construtor
    CriadorPedido --> GeradorId : recebe pelo construtor
```
 
### Alternativa descartada
- **Classe só com métodos `static`:** não tem como ser passada como dependência.
- **Passar os valores "na mão" para cada classe:** espalharia a taxa e o raio por todo o código, e cada mudança exigiria alterar vários lugares.
 
### Riscos do Singleton e como evitamos a dependência escondida
**Riscos**
- **Estado global disfarçado:** qualquer classe pode chamar `getInstance()` e alterar a configuração sem que isso apareça na assinatura dela. Fica difícil saber quem mudou o quê.
- **Dependência escondida:** uma classe que chama `getInstance()` lá dentro usa o Singleton sem
  declarar isso no construtor. Quem lê a assinatura não vê a dependência.
- **Testes:** não dá para substituir o Singleton por uma versão falsa, e o estado (como o contador
  de IDs) vaza de um teste para o outro.
- **Concorrência:** o estado mutável precisa ser seguro entre threads.

**Como evitamos:**
- As classes de negócio (`CriadorPedido` e os criadores concretos) dependem das **interfaces**
  `ConfiguracaoSistema` e `GeradorId`, recebidas **pelo construtor** (injeção de dependência).
  Nenhuma delas chama `getInstance()`.
- `getInstance()` é chamado em um único ponto, na montagem da aplicação (`DemoPedido`).
- A interface só expõe **leitura**. Os métodos de alteração existem apenas na classe concreta
  `ConfiguracaoGlobal`, que quem recebe a interface não enxerga.
---
## 2. Factory Method
**Status:** Implementado (E1)
 
### Problema
O pedido nasce de forma diferente conforme o canal de venda (RF04): o pedido de **balcão não tem
entrega**, o de **telefone cobra taxa de atendimento** e o de **aplicativo** segue a regra padrão.
Se amanhã surgir o canal WhatsApp, o sistema não deveria precisar mudar o código dos canais que já
funcionam.

### Participantes

| Papel | Classe | Caminho |
|---|---|---|
| Creator | `CriadorPedido` | `src/br/udesc/ceavi/ppr/projeto/pedido/criacao/CriadorPedido.java` |
| ConcreteCreator | `CriadorPedidoAplicativo`, `CriadorPedidoBalcao`, `CriadorPedidoTelefone` | `src/br/udesc/ceavi/ppr/projeto/pedido/criacao/` |
| Product | `Pedido` (abstrata) | `src/br/udesc/ceavi/ppr/projeto/pedido/Pedido.java` |
| ConcreteProduct | `PedidoAplicativo`, `PedidoBalcao`, `PedidoTelefone` | `src/br/udesc/ceavi/ppr/projeto/pedido/` |

### Diagrama

```mermaid
classDiagram
    class CriadorPedido {
        <<abstract>>
        +criarPedido(Restaurante) Pedido
        #instanciarPedido(String, Restaurante)* Pedido
    }
    class CriadorPedidoAplicativo
    class CriadorPedidoBalcao
    class CriadorPedidoTelefone
    class Pedido {
        <<abstract>>
        +getCanal()* String
        +permiteEntrega()* boolean
        +calcularTaxaAtendimento() BigDecimal
        +calcularSubtotal() BigDecimal
        +calcularTotal() BigDecimal
    }
    class PedidoAplicativo
    class PedidoBalcao
    class PedidoTelefone
    CriadorPedidoAplicativo --|> CriadorPedido
    CriadorPedidoBalcao --|> CriadorPedido
    CriadorPedidoTelefone --|> CriadorPedido
    PedidoAplicativo --|> Pedido
    PedidoBalcao --|> Pedido
    PedidoTelefone --|> Pedido
    CriadorPedido ..> Pedido : cria
    CriadorPedidoAplicativo ..> PedidoAplicativo : instancia
    CriadorPedidoBalcao ..> PedidoBalcao : instancia
    CriadorPedidoTelefone ..> PedidoTelefone : instancia
```

### Alternativa descartada

Um único método de criação com `if/else` ou `switch` sobre o canal (por exemplo, um enum
`CanalVenda`). Para incluir o WhatsApp seria preciso **alterar** essa classe, que já funciona, e
todas as regras de todos os canais ficariam misturadas num lugar só. Com o Factory Method, um novo
canal é uma nova subclasse de `Pedido` e uma nova de `CriadorPedido`, **sem mexer nas existentes**
(princípio Aberto/Fechado).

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
| Fábrica concreta | `PagFacilFactory` | `pagfacil` |
| Produtos PagFácil | `PagFacilProcessador`, `PagFacilAntifraude`, `PagFacilGeradorComprovante` | `pagfacil` |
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
 
