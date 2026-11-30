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

    @Override
    public String descricaoLonga(){
        StringBuilder desc = new StringBuilder(super.descricaoLonga());
        if(inventario.tamanho() > 1)
            desc.append("\n!{objetos.itens}!\n").append(inventario);
        else if (inventario.tamanho() == 1)
            desc.append("\n!{objetos.item}!\n").append(inventario);
        return desc.toString();
    }
}
