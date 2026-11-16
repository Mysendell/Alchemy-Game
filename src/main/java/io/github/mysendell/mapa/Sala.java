package io.github.mysendell.mapa;

import io.github.mysendell.item.Inventario;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/**
 * Representa uma sala no jogo, salas estão sempre abertas e possuem um inventário
 * @see io.github.mysendell.mapa.ILocal
 */
public class Sala implements ILocal {
    private String nome, descricao;
    private final String codigo;
    private final Map<String, ILocal> saidas;
    private final Inventario inventario;

    public Sala(@NonNull String nome, @NonNull String descricao, String codigo) {
        this.nome = nome;
        this.descricao = descricao;
        this.codigo = codigo;
        saidas = new HashMap<>();
        inventario = new Inventario();
    }

    // Construtor sem parametros para uso com Json
    public Sala(){
        codigo = null;
        saidas = new HashMap<>();
        inventario = new Inventario();
    }

    @Override
    public void adicionarSaida(@NonNull String direcao, @Nullable ILocal sala){
        saidas.put(direcao, sala);
    }

    @Override
    public String descricaoCompleta(){
        String descricaoCompleta =  "!{" + nome + "}!\n" + "!{" + descricao + "}!";
        if(inventario.tamanho() > 1)
            descricaoCompleta += "\n!{salas.itens}!\n" + inventario;
        else if (inventario.tamanho() == 1)
            descricaoCompleta += "\n!{salas.item}!\n" + inventario;

        return descricaoCompleta;
    }

    @Override
    public ILocal getSaida(@Nullable String direcao){
        return saidas.get(direcao);
    }

    @Override
    public boolean estaAberta(){
        return true;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    @Override
    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public Map<String, ILocal> getSaidas() {
        return saidas;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setNome(@NonNull String nome) {
        this.nome = nome;
    }

    public void setDescricao(@NonNull String descricao) {
        this.descricao = descricao;
    }
}
