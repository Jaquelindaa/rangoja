package br.udesc.ceavi.ppr.projeto.config;

import java.util.concurrent.atomic.AtomicLong;

public final class GeradorIdPedido implements GeradorId {

    private static final GeradorIdPedido INSTANCIA = new GeradorIdPedido();
    private final AtomicLong contador = new AtomicLong(0);

    private GeradorIdPedido() {
    }

    public static GeradorIdPedido getInstance() {
        return INSTANCIA;
    }

    @Override
    public String proximoId() {
        return String.format("PED-%06d", contador.incrementAndGet());
    }
}
