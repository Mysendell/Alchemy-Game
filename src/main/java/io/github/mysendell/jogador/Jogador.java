package io.github.mysendell.jogador;

import io.github.mysendell.item.Inventario;
import io.github.mysendell.mapa.ILocal;
import io.github.mysendell.mapa.Sala;

/**
 * Representa o jogador
 */
public class Jogador {
    private final Inventario mochila;
    private String nome;
    private Sala localAtual;

    public Jogador(double limiteInventario) {
        mochila = new Inventario(limiteInventario);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setLocalAtual(Sala localAtual) {
        this.localAtual = localAtual;
    }

    public Inventario getMochila() {
        return mochila;
    }

    public String getNome() {
        return nome;
    }

    public Sala getLocalAtual() {
        return localAtual;
    }
}
