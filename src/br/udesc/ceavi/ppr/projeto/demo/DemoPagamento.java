package br.udesc.ceavi.ppr.projeto.demo;

import br.udesc.ceavi.ppr.projeto.pagamento.Pagavel;
import br.udesc.ceavi.ppr.projeto.pagamento.ProvedorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ResumoPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ServicoPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.bancodovale.BancoDoValeFactory;
import br.udesc.ceavi.ppr.projeto.pagamento.pagFacil.PagFacilFactory;

import java.math.BigDecimal;
import java.util.List;

public class DemoPagamento {
    private static final ServicoPagamento SERVICO = new ServicoPagamento();

    /** Chamado pelo Main com os pedidos criados pelo A (List<Pedido> funciona, pois Pedido será Pagavel). */
    public static void executar(List<? extends Pagavel> pedidos) {
        System.out.println("=== 4. PAGAMENTO (RF05) ===");

        ProvedorPagamento pagFacil = new PagFacilFactory();
        ProvedorPagamento bancoDoVale = new BancoDoValeFactory();

        for (Pagavel pedido : pedidos) {
            pagar(pedido, pagFacil);
            pagar(pedido, bancoDoVale);
        }

        System.out.println();
        System.out.println("-- Antifraude: mesmo pedido, limites diferentes por provedor --");
        Pagavel alto = new PedidoDemo("PED-ALTO", new BigDecimal("350.00"));
        pagar(alto, pagFacil);
        pagar(alto, bancoDoVale);

        demonstrarIncompatibilidade(alto);
    }

    private static void pagar(Pagavel pedido, ProvedorPagamento provedor) {
        ResumoPagamento resumo = SERVICO.pagar(pedido, provedor);
        ResultadoPagamento r = resumo.resultado();
        System.out.printf("%s via %-11s -> %s%n", pedido.getId(), provedor.nome(),
                resumo.aprovado() ? "AUTORIZADO " + r.codigoAutorizacao()
                        : "RECUSADO (" + r.motivo() + ")");
        if (resumo.aprovado()) {
            System.out.print(resumo.comprovante().texto().indent(4));
        }
    }

    private static void demonstrarIncompatibilidade(Pagavel pedido) {
        System.out.println();
        System.out.println("-- Misturando peças: autorização PagFácil + comprovante BancoDoVale --");
        ResultadoPagamento autorizacao = new PagFacilFactory().criarProcessador().processar(pedido);
        try {
            new BancoDoValeFactory().criarGeradorComprovante().gerar(pedido, autorizacao);
        } catch (IllegalArgumentException e) {
            System.out.println("  ERRO ESPERADO: " + e.getMessage());
        }
    }

    private record PedidoDemo(String id, BigDecimal total) implements Pagavel {
        @Override public String getId() { return id; }

        @Override
        public BigDecimal calcularSubtotal() {
            return total;
        }
    }

    /** Roda só esta demo, sem depender do Pedido do Integrante A. */
    public static void main(String[] args) {
        executar(List.of(
                new PedidoDemo("PED-000001", new BigDecimal("58.30")),
                new PedidoDemo("PED-000002", new BigDecimal("15.95")),
                new PedidoDemo("PED-000003", new BigDecimal("27.20"))));
    }
}
