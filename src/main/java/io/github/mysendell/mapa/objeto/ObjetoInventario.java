package io.github.mysendell.mapa.objeto;

import io.github.mysendell.item.Inventario;

public abstract class ObjetoInventario extends Objeto{
    protected final Inventario inventario;

    public ObjetoInventario(String nome, String descricao, String codigo, Inventario inventario) {
        super(nome, descricao, codigo);
        this.inventario = inventario;
    }

    public Inventario getInventario() {
        return inventario;
    }
}
