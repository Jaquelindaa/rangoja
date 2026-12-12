package br.udesc.ceavi.ppr.projeto.pagamento.pagFacil;

import br.udesc.ceavi.ppr.projeto.pagamento.GeradorComprovante;
import br.udesc.ceavi.ppr.projeto.pagamento.ProcessadorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ProvedorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ValidadorAntifraude;

public class PagFacilFactory implements ProvedorPagamento {
    public static final String NOME = "PagFácil";

    @Override
    public String nome() {
        return NOME;
    }

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new PagFacilProcessador();
    }

    @Override
    public GeradorComprovante criarGeradorComprovante() {
        return new PagFacilGeradorComprovante();
    }

    @Override
    public ValidadorAntifraude criarValidadorAntifraude() {
        return new PagFacilAntifraude();
    }
}