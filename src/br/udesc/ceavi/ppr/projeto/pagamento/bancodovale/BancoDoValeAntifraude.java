package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.pagamento.Pagavel;
import br.udesc.ceavi.ppr.projeto.pagamento.ValidadorAntifraude;

import java.math.BigDecimal;
import java.util.Objects;

public class BancoDoValeAntifraude implements ValidadorAntifraude {
    private static final BigDecimal LIMITE = new BigDecimal("300.00");

    @Override
    public boolean aprovar(Pagavel pedido) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        return pedido.calcularSubtotal().compareTo(LIMITE) <= 0;
    }
}