package br.udesc.ceavi.ppr.projeto.legado.cardapio;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record ItemCardapio(long id, String nome, String descricao,
                           BigDecimal preco, Categoria categoria, int minutosPreparo) {
    public ItemCardapio{
        if(nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório");
        if(preco == null || preco.signum() <= 0) throw new IllegalArgumentException("Preço deve ser > 0");
        if(categoria == null) throw new IllegalArgumentException("Categoria obrigatiria");
        if(minutosPreparo < 0) throw new IllegalArgumentException("Tempo de preparo inválido");
        preco = preco.setScale(2, RoundingMode.Helf_up);
    }

}
