package br.udesc.ceavi.ppr.projeto;

import br.udesc.ceavi.ppr.projeto.demo.DemoCardapio;
import br.udesc.ceavi.ppr.projeto.demo.DemoPagamento;
import br.udesc.ceavi.ppr.projeto.demo.DemoPedido;
import br.udesc.ceavi.ppr.projeto.pedido.Pedido;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DemoCardapio.executar();
        System.out.println();
        List<Pedido> pedidos = DemoPedido.executar();
        System.out.println();
        DemoPagamento.executar(pedidos);
    }
}
