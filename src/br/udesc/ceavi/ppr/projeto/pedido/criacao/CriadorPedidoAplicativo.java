package br.udesc.ceavi.ppr.projeto.pedido.criacao;

import br.udesc.ceavi.ppr.projeto.cardapio.Restaurante;
import br.udesc.ceavi.ppr.projeto.config.ConfiguracaoSistema;
import br.udesc.ceavi.ppr.projeto.config.GeradorId;
import br.udesc.ceavi.ppr.projeto.pedido.Pedido;
import br.udesc.ceavi.ppr.projeto.pedido.PedidoAplicativo;

public class CriadorPedidoAplicativo extends CriadorPedido {

    public CriadorPedidoAplicativo(GeradorId geradorId, ConfiguracaoSistema configuracao) {
        super(geradorId, configuracao);
    }

    @Override
    protected Pedido instanciarPedido(String id, Restaurante restaurante) {
        return new PedidoAplicativo(id, restaurante, getConfiguracao().getTaxaServico());
    }
}
