package br.udesc.ceavi.ppr.projeto.pagamento;

import java.math.BigDecimal;
import java.util.Objects;

public class ServicoPagamento {
    public ResumoPagamento pagar(Pagavel pedido, ProvedorPagamento provedor) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        Objects.requireNonNull(provedor, "Provedor obrigatório");

        String idPedido = Objects.requireNonNull(pedido.getId(), "Identificador do pedido obrigatório");
        if (idPedido.isBlank()) {
            throw new IllegalArgumentException("Identificador do pedido não pode ser vazio");
        }

        BigDecimal subtotal = Objects.requireNonNull(
                pedido.calcularSubtotal(), "Subtotal do pedido obrigatório");
        if (subtotal.signum() < 0) {
            throw new IllegalArgumentException("Subtotal do pedido não pode ser negativo");
        }

        String nomeProvedor = Objects.requireNonNull(provedor.nome(), "Nome do provedor obrigatório");
        if (nomeProvedor.isBlank()) {
            throw new IllegalArgumentException("Nome do provedor não pode ser vazio");
        }

        ValidadorAntifraude validador = Objects.requireNonNull(
                provedor.criarValidadorAntifraude(), "Validador antifraude obrigatório");
        if (!validador.aprovar(pedido)) {
            return new ResumoPagamento(pedido,
                    ResultadoPagamento.recusado(nomeProvedor, "Recusado pelo antifraude"), null);
        }

        ProcessadorPagamento processador = Objects.requireNonNull(
                provedor.criarProcessador(), "Processador de pagamento obrigatório");
        ResultadoPagamento resultado = Objects.requireNonNull(
                processador.processar(pedido), "Resultado do pagamento obrigatório");
        if (!nomeProvedor.equals(resultado.provedor())) {
            throw new IllegalStateException("O processador retornou um resultado de outro provedor");
        }
        if (!resultado.aprovado()) {
            return new ResumoPagamento(pedido, resultado, null);
        }

        GeradorComprovante gerador = Objects.requireNonNull(
                provedor.criarGeradorComprovante(), "Gerador de comprovante obrigatório");
        Comprovante comprovante = Objects.requireNonNull(
                gerador.gerar(pedido, resultado), "Comprovante obrigatório para pagamento aprovado");
        if (!nomeProvedor.equals(comprovante.provedor())) {
            throw new IllegalStateException("O comprovante foi gerado por outro provedor");
        }
        return new ResumoPagamento(pedido, resultado, comprovante);
    }
}