package br.udesc.ceavi.ppr.projeto.pagamento;

public interface ProcessadorPagamento {
    ResultadoPagamento processar(Pagavel pedido);
}