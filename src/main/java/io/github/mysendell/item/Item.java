package io.github.mysendell.item;

/**
 * Representa um item
 */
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

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String descricaoCompleta(){
        return "!{"+codigo+"}! | !{"+nome+"}! | !{"+descricao+"}! | "+peso+"!{misc.kilos}!";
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
}
