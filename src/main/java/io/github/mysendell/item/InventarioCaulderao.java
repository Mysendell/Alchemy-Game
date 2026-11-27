package io.github.mysendell.item;

import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;

public class InventarioCaulderao extends Inventario{
    private final Map<String, Item> itensNovos;

    public InventarioCaulderao() {
        super();
        this.itensNovos = new HashMap<>();
    }

    public Item[] getItensNovos(){
        Item[] itensArray =  itensNovos.values().toArray(new Item[0]);
        itensNovos.clear();
        return itensArray;
    }

    @Override
    public boolean adicionarItem(@NonNull Item item){
        boolean adicionado = super.adicionarItem(item);
        if(adicionado)
            itensNovos.put(item.getCodigo(), item);
        return adicionado;
    }

    @Override
    public boolean removeItem(@NonNull Item item){
        boolean removido = super.removeItem(item);
        if(removido)
            itensNovos.remove(item.getCodigo(), item);
        return removido;
    }
}
