package br.udesc.ceavi.ppr.projeto.pedido.criacao;

import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;
import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoSistema;
import br.udesc.ceavi.ppr.projeto.config.GeradorId;
import br.udesc.ceavi.ppr.projeto.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pedido.PedidoTelefone;

public class CriadorPedidoTelefone extends CriadorPedido {

    public CriadorPedidoTelefone(GeradorId geradorId, ConfiguracaoSistema configuracao) {
        super(geradorId, configuracao);
    }

    @Override
    protected Pedido instanciarPedido(String id, Restaurante restaurante) {
        return new PedidoTelefone(id, restaurante,
                getConfiguracao().getTaxaServico(),
                getConfiguracao().getTaxaAtendimentoTelefone());
    }
}
