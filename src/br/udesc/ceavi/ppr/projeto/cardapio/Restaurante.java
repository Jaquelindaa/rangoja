package br.udesc.ceavi.ppr.projeto.cardapio;

import java.math.BigDecimal;
import java.util.*;

public class Restaurante {
    private final long id;
    private final String nome;
    private final String endereco;
    private final List<ItemCardapio> cardapio = new ArrayList<>();

    public Restaurante(long id, String nome, String endereco){
        if(nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório");
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
    }

    public void adicionarItem(ItemCardapio item){
        cardapio.add(Objects.requireNonNull(item, "Item obrigatório"));
    }

    public long getId(){ return id;}
    public String getNome(){ return nome;}
    public String getEndereco(){ return endereco;}
    public  List<ItemCardapio> getCardapio(){ return Collections.unmodifiableList(cardapio);}
}
