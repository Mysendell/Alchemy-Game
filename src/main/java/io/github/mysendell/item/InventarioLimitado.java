package io.github.mysendell.item;

import org.jspecify.annotations.NonNull;

public class InventarioLimitado extends Inventario{
    int limite;

    public InventarioLimitado(int limite) {
        super();
        this.limite = limite;
    }

    @Override
    public boolean adicionarItem(@NonNull Item item){
        if(getItens().size() >= limite)
            return false;
        return super.adicionarItem(item);
    }
}
