package br.udesc.ceavi.ppr.projeto.pagamento;

import java.util.Objects;

public record ResultadoPagamento(boolean aprovado, String provedor,
                                 String codigoAutorizacao, String motivo) {
    public ResultadoPagamento {
        Objects.requireNonNull(provedor, "Provedor obrigatório");
        if (provedor.isBlank()) {
            throw new IllegalArgumentException("Provedor não pode ser vazio");
        }

        if (aprovado) {
            Objects.requireNonNull(codigoAutorizacao, "Código de autorização obrigatório");
            if (codigoAutorizacao.isBlank() || motivo != null) {
                throw new IllegalArgumentException(
                        "Resultado aprovado deve ter autorização e não ter motivo de recusa");
            }
        } else {
            Objects.requireNonNull(motivo, "Motivo da recusa obrigatório");
            if (motivo.isBlank() || codigoAutorizacao != null) {
                throw new IllegalArgumentException(
                        "Resultado recusado deve ter motivo e não ter autorização");
            }
        }
    }

    public static ResultadoPagamento autorizado(String provedor, String codigo) {
        return new ResultadoPagamento(true, provedor, codigo, null);
    }

    public static ResultadoPagamento recusado(String provedor, String motivo) {
        return new ResultadoPagamento(false, provedor, null, motivo);
    }
}