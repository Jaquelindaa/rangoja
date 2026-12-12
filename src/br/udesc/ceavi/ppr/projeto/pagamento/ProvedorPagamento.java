package br.udesc.ceavi.ppr.projeto.pagamento;

/** Fábrica abstrata dos componentes pertencentes a um provedor de pagamento. */
public interface ProvedorPagamento {
    String nome();

    ProcessadorPagamento criarProcessador();

    GeradorComprovante criarGeradorComprovante();

    ValidadorAntifraude criarValidadorAntifraude();
}