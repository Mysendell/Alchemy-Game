package io.github.mysendell.mapa.objeto;

import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public abstract class Objeto {
    private String nome, descricao;
    private final String codigo;
    private final List<String> requerimentos;

    public Objeto(String nome, String descricao, String codigo) {
        this.nome = nome;
        this.descricao = descricao;
        this.codigo = codigo;
        requerimentos = new ArrayList<>();
    }

    public List<String> getRequerimentos() {
        return requerimentos;
    }

    abstract public @NonNull ResultadoSimples executar(@NonNull Mapa mapa, @NonNull Jogador jogador);

    abstract public @NonNull ResultadoSimples usarItem(@NonNull Mapa mapa, @NonNull Jogador jogador, @NonNull Item item);

    public String descricaoLonga(){
        return descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
