package br.udesc.ceavi.ppr.projeto.pagamento.pagFacil;

import br.udesc.ceavi.ppr.projeto.pagamento.Pagavel;
import br.udesc.ceavi.ppr.projeto.pagamento.ValidadorAntifraude;

import java.math.BigDecimal;
import java.util.Objects;

public class PagFacilAntifraude implements ValidadorAntifraude {
    private static final BigDecimal LIMITE = new BigDecimal("500.00");

    @Override
    public boolean aprovar(Pagavel pedido) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        return pedido.calcularSubtotal().compareTo(LIMITE) <= 0;
    }
}