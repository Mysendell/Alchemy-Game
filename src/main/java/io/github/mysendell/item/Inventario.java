package io.github.mysendell.item;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/**
 * Representa um inventario, armazenado em uma {@code Map<String, Item>}
 * <br>
 * Pode conter um limite de peso, ou ser ilimitado
 * @see Item
 */
public class Inventario {
    private Double pesoAtual, pesoMaximo;
    private final Map<String, Item> itens;

    /**
     * Instancia um inventário com limite de peso
     * @param pesoMaximo o peso máximo
     */
    public Inventario(Double pesoMaximo) {
        this.pesoMaximo = pesoMaximo;
        pesoAtual = 0.0;
        itens = new HashMap<>();
    }

    /**
     * Instancia um inventário sem limite de peso
     */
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

    @Override
    public String toString(){
        if(itens.isEmpty())
            return "\t!{itens.vazio}!";
        StringBuilder descricao = new StringBuilder();
        for(Item item : itens.values()){
            descricao.append("\t").append(item.descricaoCompleta()).append("\n");
        }
        descricao.deleteCharAt(descricao.length()-1);
        return descricao.toString();
    }

    public @Nullable Item getItem(@Nullable String codigo){
        return itens.get(codigo);
    }

    public boolean possueItem(@NonNull String codigo){
        return itens.containsKey(codigo);
    }

    public boolean vazio(){
        return itens.isEmpty();
    }

    public int tamanho(){
        return itens.size();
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
