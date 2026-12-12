package br.udesc.ceavi.ppr.projeto.pagamento;

import java.math.BigDecimal;

public interface Pagavel {
    String getId();

    BigDecimal calcularSubtotal();
}