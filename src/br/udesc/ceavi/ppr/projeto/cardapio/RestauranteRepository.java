package br.udesc.ceavi.ppr.projeto.cardapio;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class RestauranteRepository {
    private final Map<Long, Restaurante> restaurantes = new LinkedHashMap<>();

    public void salvar(Restaurante restaurante) {
        Objects.requireNonNull(restaurante, "Restaurante obrigatório");
        if (restaurantes.containsKey(restaurante.getId())) {
            throw new IllegalArgumentException("Já existe restaurante com id " + restaurante.getId());
        }
        restaurantes.put(restaurante.getId(), restaurante);
    }

    public Optional<Restaurante> buscarPorId(long id) {
        return Optional.ofNullable(restaurantes.get(id));
    }

    public List<Restaurante> listar() {
        return List.copyOf(restaurantes.values());
    }
}
