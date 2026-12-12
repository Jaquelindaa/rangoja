package br.udesc.ceavi.ppr.projeto.pagamento;

public interface ValidadorAntifraude {
    boolean aprovar(Pagavel pedido);
}