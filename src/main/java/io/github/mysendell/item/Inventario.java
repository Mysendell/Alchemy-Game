package io.github.mysendell.item;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Inventario {
    private Double pesoAtual, pesoMaximo;
    private Map<String, Item> itens;

    public Inventario(Double pesoMaximo) {
        this.pesoMaximo = pesoMaximo;
        pesoAtual = 0.0;
        itens = new HashMap<>();
    }

    public Inventario() {
        this.pesoMaximo = null;
        pesoAtual = 0.0;
        itens = new HashMap<>();
    }

    public boolean adicionarItem(@NonNull Item item){
        if(!itemCabe(item))
            return false;
        itens.put(item.getCodigo(), item);
        pesoAtual += item.getPeso();
        return true;
    }

    public boolean removeItem(@NonNull Item item){
        String codigo = item.getCodigo();
        if(!itens.containsKey(codigo))
            return false;
        itens.remove(codigo);
        pesoAtual -= item.getPeso();
        return true;
    }

    public boolean itemCabe(@NonNull Item item){
        return pesoMaximo == null || (item.getPeso() <= pesoMaximo - pesoAtual);
    }

    public Double getPesoMaximo() {
        return pesoMaximo;
    }

    public void setPesoMaximo(Double pesoMaximo) {
        this.pesoMaximo = pesoMaximo;
    }

    public Double getPesoAtual() {
        return pesoAtual;
    }

    public Map<String, Item> getItens() {
        return itens;
    }
}
