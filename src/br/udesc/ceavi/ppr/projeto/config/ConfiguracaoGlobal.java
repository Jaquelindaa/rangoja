package br.udesc.ceavi.ppr.projeto.config;

import java.math.BigDecimal;

public final class ConfiguracaoGlobal implements ConfiguracaoSistema {

    private static final ConfiguracaoGlobal INSTANCIA = new ConfiguracaoGlobal();
    private volatile BigDecimal taxaServico = new BigDecimal("0.05");
    private volatile BigDecimal taxaAtendimentoTelefone = new BigDecimal("2.00");
    private volatile int raioMaximoEntregaKm = 10;

    private ConfiguracaoGlobal() {
    }

    public static ConfiguracaoGlobal getInstance() {
        return INSTANCIA;
    }

    @Override
    public BigDecimal getTaxaServico() {
        return taxaServico;
    }

    @Override
    public BigDecimal getTaxaAtendimentoTelefone() {
        return taxaAtendimentoTelefone;
    }

    @Override
    public int getRaioMaximoEntregaKm() {
        return raioMaximoEntregaKm;
    }

    public void setTaxaServico(BigDecimal taxaServico) {
        if (taxaServico == null || taxaServico.signum() < 0) {
            throw new IllegalArgumentException("Taxa de serviço deve ser maior ou igual a zero");
        }
        this.taxaServico = taxaServico;
    }

    public void setTaxaAtendimentoTelefone(BigDecimal taxaAtendimentoTelefone) {
        if (taxaAtendimentoTelefone == null || taxaAtendimentoTelefone.signum() < 0) {
            throw new IllegalArgumentException("Taxa de atendimento deve ser maior ou igual a zero");
        }
        this.taxaAtendimentoTelefone = taxaAtendimentoTelefone;
    }

    public void setRaioMaximoEntregaKm(int raioMaximoEntregaKm) {
        if (raioMaximoEntregaKm <= 0) {
            throw new IllegalArgumentException("Raio de entrega deve ser maior que zero");
        }
        this.raioMaximoEntregaKm = raioMaximoEntregaKm;
    }
}
