package br.udesc.ceavi.ppr.projeto.pedido;

import br.udesc.ceavi.ppr.projeto.cardapio.ItemCardapio;

import java.math.BigDecimal;
import java.util.Objects;

public final class ItemPedido {

    private final ItemCardapio item;
    private final int quantidade;
    private final BigDecimal precoUnitario;

    public ItemPedido(ItemCardapio item, int quantidade) {
        this.item = Objects.requireNonNull(item, "Item obrigatório");
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        this.quantidade = quantidade;
        this.precoUnitario = item.preco();
    }

    public ItemCardapio getItem() {
        return item;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public BigDecimal calcularSubtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
