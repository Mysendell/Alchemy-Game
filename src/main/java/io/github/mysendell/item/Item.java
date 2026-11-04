package io.github.mysendell.item;

public class Item {
    private String nome;
    private String descricao;
    private double peso;
    private String codigo;

    public Item(String nome, String descricao, double peso, String codigo) {
        this.nome = nome;
        this.descricao = descricao;
        this.peso = peso;
        this.codigo = codigo;
    }
}
