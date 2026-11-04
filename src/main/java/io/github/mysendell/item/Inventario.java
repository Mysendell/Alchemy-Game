package io.github.mysendell.item;

import java.util.LinkedList;
import java.util.List;

public class Inventario {
    private Double pesoAtual, pesoMaximo;
    private List<Item> itens;

    public Inventario(Double pesoMaximo) {
        this.pesoMaximo = pesoMaximo;
        pesoAtual = 0.0;
        itens = new LinkedList<>();
    }

    public Inventario() {
        this.pesoMaximo = null;
        pesoAtual = 0.0;
        itens = new LinkedList<>();
    }
}
