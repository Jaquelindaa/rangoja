package br.udesc.ceavi.ppr.projeto.pedido;

import br.udesc.ceavi.ppr.projeto.cardapio.ItemCardapio;
import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;
import br.udesc.ceavi.ppr.projeto.pagamento.Pagavel;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class Pedido implements Pagavel {

    private final String id;
    private final Restaurante restaurante;
    private final BigDecimal taxaServico;
    private final List<ItemPedido> itens = new ArrayList<>();

    protected Pedido(String id, Restaurante restaurante, BigDecimal taxaServico) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Identificador obrigatório");
        }
        this.id = id;
        this.restaurante = Objects.requireNonNull(restaurante, "Restaurante obrigatório");
        this.taxaServico = Objects.requireNonNull(taxaServico, "Taxa de serviço obrigatória");
    }

    public abstract String getCanal();

    public abstract boolean permiteEntrega();

    public BigDecimal calcularTaxaAtendimento() {
        return BigDecimal.ZERO.setScale(2);
    }

    public void adicionarItem(ItemCardapio item, int quantidade) {
        Objects.requireNonNull(item, "Item obrigatório");
        if (!restaurante.getCardapio().contains(item)) {
            throw new IllegalArgumentException("O item '" + item.nome()
                    + "' não pertence ao cardápio de " + restaurante.getNome());
        }
        itens.add(new ItemPedido(item, quantidade));
    }

    @Override
    public String getId() {
        return id;
    }

    public Restaurante getRestaurante() {
        return restaurante;
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    @Override
    public BigDecimal calcularSubtotal() {
        BigDecimal soma = BigDecimal.ZERO;
        for (ItemPedido itemPedido : itens) {
            soma = soma.add(itemPedido.calcularSubtotal());
        }
        return soma.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularTaxaServico() {
        return calcularSubtotal().multiply(taxaServico).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularTotal() {
        return calcularSubtotal().add(calcularTaxaServico()).add(calcularTaxaAtendimento());
    }
}
