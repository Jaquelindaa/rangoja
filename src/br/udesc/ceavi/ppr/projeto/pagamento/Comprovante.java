package br.udesc.ceavi.ppr.projeto.pagamento;

import java.util.Objects;

public record Comprovante(String provedor, String texto) {
    public Comprovante {
        Objects.requireNonNull(provedor, "Provedor obrigatório");
        Objects.requireNonNull(texto, "Texto do comprovante obrigatório");
        if (provedor.isBlank() || texto.isBlank()) {
            throw new IllegalArgumentException("Provedor e texto do comprovante não podem ser vazios");
        }
    }
}