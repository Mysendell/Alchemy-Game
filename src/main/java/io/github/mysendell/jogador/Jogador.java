package io.github.mysendell.jogador;

import io.github.mysendell.item.Inventario;
import io.github.mysendell.mapa.ILocal;

/**
 * Representa o jogador
 */
public class Jogador {
    private final Inventario mochila;
    private String nome;
    private ILocal localAtual;

    public Jogador(double limiteInventario) {
        mochila = new Inventario(limiteInventario);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setLocalAtual(ILocal localAtual) {
        this.localAtual = localAtual;
    }

    public Inventario getMochila() {
        return mochila;
    }

    public String getNome() {
        return nome;
    }

    public ILocal getLocalAtual() {
        return localAtual;
    }
}
