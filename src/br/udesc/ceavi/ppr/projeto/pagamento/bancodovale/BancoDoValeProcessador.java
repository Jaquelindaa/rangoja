package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.pagamento.Pagavel;
import br.udesc.ceavi.ppr.projeto.pagamento.ProcessadorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;

import java.util.Objects;

public class BancoDoValeProcessador implements ProcessadorPagamento {
    @Override
    public ResultadoPagamento processar(Pagavel pedido) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        String idPedido = Objects.requireNonNull(pedido.getId(), "Identificador do pedido obrigatório");
        int numero = Math.floorMod(("BDV" + idPedido).hashCode(), 100_000_000);
        return ResultadoPagamento.autorizado(BancoDoValeFactory.NOME, String.format("BDV-%08d", numero));
    }
}