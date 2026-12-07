package io.github.mysendell.item;

import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;

public class InventarioCaldeirao extends Inventario{
    private final Map<String, Item> itensNovos;

    public InventarioCaldeirao() {
        super();
        this.itensNovos = new HashMap<>();
    }

    public Item[] getItensNovos(){
        Item[] itensArray =  itensNovos.values().toArray(new Item[0]);
        itensNovos.clear();
        return itensArray;
    }

    /**
     * Adiciona um item ao caldeirão.
     * @param item o item a ser adicionado.
     * @return true se foi possível adicionar o item.
     */

    @Override
    public boolean adicionarItem(@NonNull Item item){
        boolean adicionado = super.adicionarItem(item);
        if(adicionado)
            itensNovos.put(item.getCodigo(), item);
        return adicionado;
    }

    /**
     * Remove um item do caldeirão.
     * @param item o item a ser removido.
     * @return true se foi possível remover o item.
     */

    @Override
    public boolean removeItem(@NonNull Item item){
        boolean removido = super.removeItem(item);
        if(removido)
            itensNovos.remove(item.getCodigo(), item);
        return removido;
    }
}
