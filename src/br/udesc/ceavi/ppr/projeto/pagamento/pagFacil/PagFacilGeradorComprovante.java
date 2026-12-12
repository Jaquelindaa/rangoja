package br.udesc.ceavi.ppr.projeto.pagamento.pagFacil;

import br.udesc.ceavi.ppr.projeto.pagamento.Comprovante;
import br.udesc.ceavi.ppr.projeto.pagamento.GeradorComprovante;
import br.udesc.ceavi.ppr.projeto.pagamento.Pagavel;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;

import java.util.Locale;
import java.util.Objects;

public class PagFacilGeradorComprovante implements GeradorComprovante {
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    @Override
    public Comprovante gerar(Pagavel pedido, ResultadoPagamento resultado) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        Objects.requireNonNull(resultado, "Resultado do pagamento obrigatório");
        if (!resultado.aprovado() || !PagFacilFactory.NOME.equals(resultado.provedor())) {
            throw new IllegalArgumentException(
                    "Comprovante PagFácil exige autorização aprovada do PagFácil (recebido: "
                            + resultado.provedor() + ")");
        }
        String texto = String.format(PT_BR, "[PagFácil] Pedido %s | R$ %,.2f | Aut. %s | APROVADO",
                pedido.getId(), pedido.calcularSubtotal(), resultado.codigoAutorizacao());
        return new Comprovante(PagFacilFactory.NOME, texto);
    }
}