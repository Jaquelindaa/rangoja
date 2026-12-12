package br.udesc.ceavi.ppr.projeto.pagamento;

import java.util.Objects;

public record ResumoPagamento(Pagavel pedido, ResultadoPagamento resultado, Comprovante comprovante) {
    public ResumoPagamento {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        Objects.requireNonNull(resultado, "Resultado do pagamento obrigatório");
        if (resultado.aprovado() != (comprovante != null)) {
            throw new IllegalArgumentException(
                    "Pagamento aprovado exige comprovante; pagamento recusado não deve ter comprovante");
        }
    }

    public boolean aprovado() {
        return resultado.aprovado();
    }
}