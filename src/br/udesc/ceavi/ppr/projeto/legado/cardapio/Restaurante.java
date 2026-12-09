package br.udesc.ceavi.ppr.projeto.legado.cardapio;

import java.math.BigDecimal;
import java.util.*;

public class Restaurante {
    private final long id;
    private final String nome;
    private final List<ItemCardapio> cardapio = new ArrayList<>();
    private long proximoIdItem = 1;

    public Restaurante(long id, String nome){
        if(nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório");
        this.id = id;
        this.nome = nome;
    }

    public ItemCardapio adicionarItem(String nome, String desc, BigDecimal preco, Categoria cat, int minutosPreparo){
        ItemCardapio item = new ItemCardapio(proximoIdItem++, nome, desc, preco, cat, minutosPreparo);
        cardapio.add(item);
        return item;
    }

    public long getId(){ return id;}
    public String getNome(){ return nome;}
    public  List<ItemCardapio> getCardapio(){ return Collections.unmodifiableList(cardapio);}
}
