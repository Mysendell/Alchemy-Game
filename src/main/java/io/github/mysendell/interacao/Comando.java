package io.github.mysendell.interacao;

public class Comando {
    ComandosValidos comandoPrincipal;
    String modificador;

    public Comando(ComandosValidos comandoPrincipal, String modificador) {
        this.comandoPrincipal = comandoPrincipal;
        this.modificador = modificador;
    }

    public ComandosValidos getComandoPrincipal() {
        return comandoPrincipal;
    }

    public String getModificador() {
        return modificador;
    }
}
