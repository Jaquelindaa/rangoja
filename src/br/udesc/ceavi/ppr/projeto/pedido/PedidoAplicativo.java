package br.udesc.ceavi.ppr.projeto.pedido;

import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;

import java.math.BigDecimal;

public class PedidoAplicativo extends Pedido {

    public PedidoAplicativo(String id, Restaurante restaurante, BigDecimal taxaServico) {
        super(id, restaurante, taxaServico);
    }

    @Override
    public String getCanal() {
        return "Aplicativo";
    }

    @Override
    public boolean permiteEntrega() {
        return true;
    }
}
