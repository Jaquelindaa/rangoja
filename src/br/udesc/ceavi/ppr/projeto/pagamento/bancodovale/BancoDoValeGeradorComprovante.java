package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.pagamento.Comprovante;
import br.udesc.ceavi.ppr.projeto.pagamento.GeradorComprovante;
import br.udesc.ceavi.ppr.projeto.pagamento.Pagavel;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;

import java.util.Locale;
import java.util.Objects;

public class BancoDoValeGeradorComprovante implements GeradorComprovante {
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    @Override
    public Comprovante gerar(Pagavel pedido, ResultadoPagamento resultado) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        Objects.requireNonNull(resultado, "Resultado do pagamento obrigatório");
        if (!resultado.aprovado() || !BancoDoValeFactory.NOME.equals(resultado.provedor())) {
            throw new IllegalArgumentException(
                    "Comprovante BancoDoVale exige autorização aprovada do BancoDoVale (recebido: "
                            + resultado.provedor() + ")");
        }
        String modelo = """
                === BANCO DO VALE ===
                Pedido.....: %s
                Valor......: R$ %,.2f
                Autorização: %s
                Situação...: APROVADA
                =====================
                """;
        String texto = String.format(PT_BR, modelo,
                pedido.getId(), pedido.calcularSubtotal(), resultado.codigoAutorizacao());
        return new Comprovante(BancoDoValeFactory.NOME, texto);
    }
}