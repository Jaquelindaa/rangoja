# RangoJá

Núcleo de uma plataforma de pedidos e delivery para restaurantes do Alto Vale do Itajaí,
desenvolvido como projeto semestral da disciplina **Padrões de Projeto (55PPR)**. O foco é um núcleo de domínio bem projetado, fácil de
estender, em que cada padrão de projeto resolve um problema real do negócio.

## Integrantes

| Nome | GitHub |
|---|---|
| Jaqueline Mondini | [@Jaquelindaa_](https://github.com/Jaquelindaa) |
| Danieli Maria Batista | [@DanieliBatista](https://github.com/DanieliBatista) |

## Requisitos

- Java **17 ou superior**
- Nenhuma biblioteca externa ou framework: Java puro

## Como executar

### Pelo IntelliJ IDEA

1. Abra a pasta do projeto (`File → Open`).
2. Confira se há um JDK 17+ configurado em `File → Project Structure → Project → SDK`.
3. Abra `src/br/udesc/ceavi/ppr/projeto/Main.java` e clique em ▶ **Run**.

### Pelo terminal

A partir da raiz do projeto:

```
javac -d out -sourcepath src src/br/udesc/ceavi/ppr/projeto/Main.java
java -cp out br.udesc.ceavi.ppr.projeto.Main
```

## Funcionalidades

| Requisito | Descrição | Entrega | Status |
|---|---|---|---|
| RF01 | Cadastro de restaurantes e itens de cardápio | E1 | C |
| RF02 | Criação de pedidos com um ou mais itens e cálculo do subtotal | E1 | C |
| RF03 | Configurações globais e geração de identificadores únicos de pedido | E1 | C |
| RF04 | Criação de pedidos conforme o canal de venda (aplicativo, balcão, telefone) | E1 | C |
| RF05 | Pagamento por diferentes provedores com objetos compatíveis entre si | E1 | C |
| RF06 | Montagem de lanches personalizados passo a passo, com validação | E2 | I |
| RF07 | Integração com o serviço legado de rastreamento GeoTrack | E2 | I |
| RF08 | Operação única de checkout | E2 | I |
| RF09 | Extras combináveis nos itens do pedido | E2 | I |
| RF10 | Cálculo de frete por modalidade e cupons de desconto | E3 | I |
| RF11 | Fluxo padrão de processamento e relatórios de vendas (texto e CSV) | E3 | I |
| RF12 | Acompanhamento de status com notificações automáticas | E3 | I |
| RF13 | Carrinho com desfazer/refazer, histórico e fila da cozinha | E3 | I |
| RF14 | Menu de console integrando todas as funcionalidades | E3 | I |

Legenda: [I] A iniciar · [EA] Em andamento · [C] Concluído

## Padrões de projeto

| Padrão | Categoria | Onde é aplicado | Entrega |
|---|---|---|---|
| Singleton | Criacional | Configuração global e gerador de IDs (RF03) | E1 |
| Factory Method | Criacional | Criação de pedidos por canal de venda (RF04) | E1 |
| Abstract Factory | Criacional | Provedores de pagamento (RF05) | E1 |
| Builder | Criacional | Lanches personalizados (RF06) | E2 |
| Adapter | Estrutural | Integração com o GeoTrack (RF07) | E2 |
| Facade | Estrutural | Checkout (RF08) | E2 |
| Decorator | Estrutural | Extras dos itens (RF09) | E2 |
| Strategy | Comportamental | Frete e cupons (RF10) | E3 |
| Template Method | Comportamental | Processamento de pedidos / relatórios (RF11) | E3 |
| Observer | Comportamental | Notificações de status (RF12) | E3 |
| Command | Comportamental | Carrinho e fila da cozinha (RF13) | E3 |

Detalhes de cada padrão (problema, participantes, diagrama e alternativa descartada) em
[docs/padroes.md](docs/padroes.md). Modelo de domínio em
[docs/modelo-dominio.md](docs/modelo-dominio.md).

## Decisões técnicas

### Valores monetários: `BigDecimal`

Todos os valores monetários usam `BigDecimal`. O tipo `double` não consegue guardar exatamente valores como 0,10. Em cálculos de preço, frete e desconto, esses erros se acumulam e geram centavos a mais ou a menos. Com `BigDecimal`, o arredondamento é explícito, ou seja, é realizado com precisão.

### Limitação (E1)
O pagamento usa `calcularSubtotal()` do pedido, e não o total com taxas.

## Estrutura do repositório

```
rangoja/
├── README.md
├── docs/
│   ├── padroes.md          # documentação de cada padrão
│   └── modelo-dominio.md   # diagrama de classes
└── src/
    └── br/udesc/ceavi/ppr/projeto/
        ├── Main.java
        ├── cardapio/       # restaurantes e itens (RF01)
        ├── config/         # Singleton: configuração e gerador de IDs (RF03)
        ├── pedido/         # pedido e itens (RF02)
        │   └── criacao/    # Factory Method por canal de venda (RF04)
        ├── pagamento/      # Abstract Factory dos provedores (RF05)
        │   ├── pagfacil/
        │   └── bancodovale/
        ├── demo/           # roteiros de demonstração chamados pelo Main
        └── legado/         # código legado fornecido
```

## Entregas

| Tag | Prazo | Conteúdo |
|---|---|---|
| v1.0 | 12/12/2026 | Padrões criacionais (sem Builder): RF01 a RF05 |
| v2.0 | 25/01/2027 | Builder e padrões estruturais: RF06 a RF09 |
| v3.0-rc | 31/01/2027 | Checkpoint da E3 e relatório de progresso |
| v3.0 | 02/02/2027 | Padrões comportamentais: RF10 a RF14 e apresentação |

## Declaração de uso de IA

Utilizamos o Claude (Anthropic) como apoio: orientação de configuração (IntelliJ, Git e GitHub),
padronização de commits e documentação, revisão de modelagem, e **revisão e apoio na criação (dúvidas) de código-base dos pacotes `config`, `pedido` e `pedido.criacao` e da `DemoPedido`**
