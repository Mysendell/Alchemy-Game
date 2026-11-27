package io.github.mysendell.alchemia;

public class CatalizadorAlchemico {
    private String nome;
    private CompostoAlchemico separa, junta, cria, remove;


    public String getNome() {
        return nome;
    }

    public CompostoAlchemico getSepara() {
        return separa;
    }

    public CompostoAlchemico getJunta() {
        return junta;
    }

    public CompostoAlchemico getCria() {
        return cria;
    }

    public CompostoAlchemico getRemove() {
        return remove;
    }
}
