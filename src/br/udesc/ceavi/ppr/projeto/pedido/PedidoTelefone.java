package br.udesc.ceavi.ppr.projeto.pedido;

import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class PedidoTelefone extends Pedido {

    private final BigDecimal taxaAtendimento;

    public PedidoTelefone(String id, Restaurante restaurante, BigDecimal taxaServico, BigDecimal taxaAtendimento) {
        super(id, restaurante, taxaServico);
        this.taxaAtendimento = Objects.requireNonNull(taxaAtendimento, "Taxa de atendimento obrigatória").setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String getCanal() {
        return "Telefone";
    }

    @Override
    public boolean permiteEntrega() {
        return true;
    }

    @Override
    public BigDecimal calcularTaxaAtendimento() {
        return taxaAtendimento;
    }
}
