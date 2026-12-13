package br.udesc.ceavi.ppr.projeto.pedido;

import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;

import java.math.BigDecimal;

public class PedidoBalcao extends Pedido {

    public PedidoBalcao(String id, Restaurante restaurante, BigDecimal taxaServico) {
        super(id, restaurante, taxaServico);
    }

    @Override
    public String getCanal() {
        return "Balcão";
    }

    @Override
    public boolean permiteEntrega() {
        return false;
    }
}
