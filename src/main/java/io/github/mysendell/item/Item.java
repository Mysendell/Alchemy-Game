package io.github.mysendell.item;

import io.github.mysendell.alchemia.CompostoAlchemico;

/**
 * Representa um item
 */
public class Item {
    private String nome;
    private String descricao;
    private double peso;
    private String codigo;
    private CompostoAlchemico composto;
    private String catalizador;

    public Item(String nome, String descricao, double peso, String codigo, CompostoAlchemico composto) {
        this.nome = nome;
        this.descricao = descricao;
        this.peso = peso;
        this.codigo = codigo;
        this.composto = composto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String descricaoCompleta(){
        return "[!{"+codigo+"}!] !{"+nome+"}! | !{"+descricao+"}! ("+peso+"!{misc.kilos}!)";
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public CompostoAlchemico getComposto() {
        return composto;
    }

    public String getCatalizador() {
        return catalizador;
    }
}
