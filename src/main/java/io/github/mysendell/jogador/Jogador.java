package io.github.mysendell.jogador;

import io.github.mysendell.item.Inventario;

public class Jogador {
    private Inventario mochila;
    private String nome;

    public Jogador(double limiteInventario) {
        mochila = new Inventario(limiteInventario);
    }
}
