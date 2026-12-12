package br.udesc.ceavi.ppr.projeto.config;

import java.math.BigDecimal;

public interface ConfiguracaoSistema {

    BigDecimal getTaxaServico();
    BigDecimal getTaxaAtendimentoTelefone();
    int getRaioMaximoEntregaKm();
}
