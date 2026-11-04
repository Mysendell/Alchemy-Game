package io.github.mysendell.mapa;

import java.util.HashMap;
import java.util.Map;

public class Sala {
    private String nome, descricao;
    private Map<String, Sala> saidas;

    public Sala(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
        saidas = new HashMap<>();
    }
}
