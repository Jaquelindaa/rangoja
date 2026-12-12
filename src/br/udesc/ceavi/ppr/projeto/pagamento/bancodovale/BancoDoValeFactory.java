package br.udesc.ceavi.ppr.projeto.pagamento.bancodovale;

import br.udesc.ceavi.ppr.projeto.pagamento.GeradorComprovante;
import br.udesc.ceavi.ppr.projeto.pagamento.ProcessadorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ProvedorPagamento;
import br.udesc.ceavi.ppr.projeto.pagamento.ValidadorAntifraude;

public class BancoDoValeFactory implements ProvedorPagamento {
    public static final String NOME = "BancoDoVale";

    @Override
    public String nome() {
        return NOME;
    }

    @Override
    public ProcessadorPagamento criarProcessador() {
        return new BancoDoValeProcessador();
    }

    @Override
    public GeradorComprovante criarGeradorComprovante() {
        return new BancoDoValeGeradorComprovante();
    }

    @Override
    public ValidadorAntifraude criarValidadorAntifraude() {
        return new BancoDoValeAntifraude();
    }
}