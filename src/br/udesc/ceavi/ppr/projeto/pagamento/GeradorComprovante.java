package br.udesc.ceavi.ppr.projeto.pagamento;

public interface GeradorComprovante {
    Comprovante gerar(Pagavel pedido, ResultadoPagamento resultado);
}