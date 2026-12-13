package br.udesc.ceavi.ppr.projeto.demo;

import br.udesc.ceavi.ppr.projeto.cardapio.Categoria;
import br.udesc.ceavi.ppr.projeto.cardapio.ItemCardapio;
import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;
import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoGlobal;
import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoSistema;
import br.udesc.ceavi.ppr.projeto.config.GeradorId;
import br.udesc.ceavi.ppr.projeto.config.GeradorIdPedido;
import br.udesc.ceavi.ppr.projeto.pedido.ItemPedido;
import br.udesc.ceavi.ppr.projeto.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pedido.criacao.CriadorPedido;
import br.udesc.ceavi.ppr.projeto.pedido.criacao.CriadorPedidoAplicativo;
import br.udesc.ceavi.ppr.projeto.pedido.criacao.CriadorPedidoBalcao;
import br.udesc.ceavi.ppr.projeto.pedido.criacao.CriadorPedidoTelefone;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class DemoPedido {
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(
            Locale.forLanguageTag("pt-BR"));

    public static List<Pedido> executar() {
        System.out.println("=== DEMO PEDIDOS (RF02, RF03 e RF04) ===");

        ConfiguracaoSistema configuracao = ConfiguracaoGlobal.getInstance();
        GeradorId geradorId = GeradorIdPedido.getInstance();
        System.out.println("Mesma instância da configuração? " + (ConfiguracaoGlobal.getInstance() == ConfiguracaoGlobal.getInstance()));
        System.out.printf("Taxa de serviço: %s%% | Taxa de atendimento (telefone): %s | Raio máximo: %d km%n",
                configuracao.getTaxaServico().multiply(BigDecimal.valueOf(100)).stripTrailingZeros().toPlainString(),
                MOEDA.format(configuracao.getTaxaAtendimentoTelefone()), configuracao.getRaioMaximoEntregaKm());

        Restaurante restaurante = new Restaurante(301L, "Lanchonete do Vale", "Rua das Flores, 10");
        ItemCardapio xBurger = new ItemCardapio("X-Burger", "Pão, hambúrguer e queijo",
                new BigDecimal("25.00"), Categoria.LANCHE, 15);
        ItemCardapio suco = new ItemCardapio("Suco de laranja", "Natural, 400 ml",
                new BigDecimal("7.50"), Categoria.BEBIDA, 5);
        restaurante.adicionarItem(xBurger);
        restaurante.adicionarItem(suco);

        CriadorPedido criadorAplicativo = new CriadorPedidoAplicativo(geradorId, configuracao);
        CriadorPedido criadorBalcao = new CriadorPedidoBalcao(geradorId, configuracao);
        CriadorPedido criadorTelefone = new CriadorPedidoTelefone(geradorId, configuracao);

        Pedido aplicativo = criadorAplicativo.criarPedido(restaurante);
        aplicativo.adicionarItem(xBurger, 2);
        aplicativo.adicionarItem(suco, 1);

        Pedido balcao = criadorBalcao.criarPedido(restaurante);
        balcao.adicionarItem(xBurger, 1);

        Pedido telefone = criadorTelefone.criarPedido(restaurante);
        telefone.adicionarItem(xBurger, 3);
        telefone.adicionarItem(suco, 2);

        List<Pedido> pedidos = List.of(aplicativo, balcao, telefone);
        pedidos.forEach(DemoPedido::imprimir);

        System.out.println();
        System.out.println("-- Regra: o pedido só aceita itens do cardápio do seu restaurante --");
        Restaurante outro = new Restaurante(302L, "Doce Vale", "Avenida Brasil, 45");
        ItemCardapio brownie = new ItemCardapio("Brownie", "Brownie de chocolate",
                new BigDecimal("14.50"), Categoria.DOCE, 12);
        outro.adicionarItem(brownie);
        try {
            aplicativo.adicionarItem(brownie, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("  ERRO ESPERADO: " + e.getMessage());
        }
        return pedidos;
    }

    private static void imprimir(Pedido pedido) {
        System.out.printf("%n%s | canal: %s | entrega: %s%n", pedido.getId(), pedido.getCanal(),
                pedido.permiteEntrega() ? "sim" : "não");
        for (ItemPedido item : pedido.getItens()) {
            System.out.printf("  %dx %s (%s cada)%n", item.getQuantidade(),
                    item.getItem().nome(), MOEDA.format(item.getPrecoUnitario()));
        }
        System.out.printf("  Subtotal: %s | Taxa de serviço: %s | Taxa de atendimento: %s | Total: %s%n",
                MOEDA.format(pedido.calcularSubtotal()),
                MOEDA.format(pedido.calcularTaxaServico()),
                MOEDA.format(pedido.calcularTaxaAtendimento()),
                MOEDA.format(pedido.calcularTotal()));
    }

    public static void main(String[] args) {
        executar();
    }
}
