package br.udesc.ceavi.ppr.projeto.pedido.criacao;

import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;
import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoSistema;
import br.udesc.ceavi.ppr.projeto.config.GeradorId;
import br.udesc.ceavi.ppr.projeto.pedido.Pedido;

import java.util.Objects;

/**
 * Creator do Factory Method.
 * Não conhece nenhum canal: delega a escolha da classe para as subclasses.
 * As dependências chegam pelo construtor (injeção), então esta classe
 * nunca chama getInstance() por conta própria.
 */
public abstract class CriadorPedido {

    private final GeradorId geradorId;
    private final ConfiguracaoSistema configuracao;

    protected CriadorPedido(GeradorId geradorId, ConfiguracaoSistema configuracao) {
        this.geradorId = Objects.requireNonNull(geradorId, "Gerador de ID obrigatório");
        this.configuracao = Objects.requireNonNull(configuracao, "Configuração obrigatória");
    }

    public Pedido criarPedido(Restaurante restaurante) {
        Objects.requireNonNull(restaurante, "Restaurante obrigatório");
        String id = geradorId.proximoId();
        return instanciarPedido(id, restaurante);
    }

    /** O Factory Method: cada criador concreto decide qual pedido instanciar. */
    protected abstract Pedido instanciarPedido(String id, Restaurante restaurante);

    protected ConfiguracaoSistema getConfiguracao() {
        return configuracao;
    }
}
