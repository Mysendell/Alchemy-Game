package io.github.mysendell.mapa.objeto;

import io.github.mysendell.item.Inventario;

public abstract class ObjetoInventario extends Objeto{
    private final Inventario inventario;

    public ObjetoInventario(String nome, String descricao, String codigo) {
        super(nome, descricao, codigo);
        this.inventario = new Inventario();
    }

    public Inventario getInventario() {
        return inventario;
    }
}
