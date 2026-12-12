package br.udesc.ceavi.ppr.projeto.pagamento.pagFacil;

import br.udesc.ceavi.ppr.projeto.pagamento.Pagavel;
import br.udesc.ceavi.ppr.projeto.pagamento.ProcessadorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ResultadoPagamento;

import java.util.Objects;

public class PagFacilProcessador implements ProcessadorPagamento {
    @Override
    public ResultadoPagamento processar(Pagavel pedido) {
        Objects.requireNonNull(pedido, "Pedido obrigatório");
        String idPedido = Objects.requireNonNull(pedido.getId(), "Identificador do pedido obrigatório");
        int numero = Math.floorMod(idPedido.hashCode(), 1_000_000);
        return ResultadoPagamento.autorizado(PagFacilFactory.NOME, String.format("PF-%06d", numero));
    }
}