package br.udesc.ceavi.ppr.projeto.demo;

import br.udesc.ceavi.ppr.projeto.cardapio.Categoria;
import br.udesc.ceavi.ppr.projeto.cardapio.ItemCardapio;
import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;
import br.udesc.ceavi.ppr.projeto.cardapio.RestauranteRepository;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class DemoCardapio {
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(
            Locale.forLanguageTag("pt-BR"));

    public static void executar() {
        RestauranteRepository restaurantes = new RestauranteRepository();

        Restaurante centro = new Restaurante(101L, "RangoJá Centro", "Rua XV de Novembro, 120");
        centro.adicionarItem(new ItemCardapio(
                "Pizza de calabresa", "Calabresa, cebola e queijo", new BigDecimal("49.90"),
                Categoria.PIZZA, 25));
        centro.adicionarItem(new ItemCardapio(
                "Guaraná 350 ml", "Bebida gelada", new BigDecimal("8.00"),
                Categoria.BEBIDA, 0));

        Restaurante doceVale = new Restaurante(202L, "Doce Vale", "Avenida Brasil, 45");
        doceVale.adicionarItem(new ItemCardapio(
                "Brownie", "Brownie de chocolate", new BigDecimal("14.50"),
                Categoria.DOCE, 12));

        restaurantes.salvar(centro);
        restaurantes.salvar(doceVale);

        System.out.println("=== DEMO CARDÁPIO (RF01) ===");
        System.out.println("Restaurantes cadastrados: " + restaurantes.listar().size());

        restaurantes.buscarPorId(101L).ifPresentOrElse(
                DemoCardapio::imprimirRestaurante,
                () -> System.out.println("Restaurante não encontrado."));

        System.out.println();
        System.out.println("-- Todos os restaurantes --");
        restaurantes.listar().forEach(restaurante ->
                System.out.printf("%d - %s%n", restaurante.getId(), restaurante.getNome()));
    }

    private static void imprimirRestaurante(Restaurante restaurante) {
        System.out.printf("%n%d - %s (%s)%n", restaurante.getId(), restaurante.getNome(),
                restaurante.getEndereco());
        System.out.println("Cardápio:");
        for (ItemCardapio item : restaurante.getCardapio()) {
            System.out.printf("  - %s | %s | %s | preparo: %d min%n",
                    item.nome(), item.categoria(), MOEDA.format(item.preco()), item.minutosPreparo());
        }
    }

    public static void main(String[] args) {
        executar();
    }
}
