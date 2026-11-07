package io.github.mysendell.interacao;

public class Comando {
    ComandosValidos comandoPrincipal;
    String parametros;

    public Comando(ComandosValidos comandoPrincipal, String parametros) {
        this.comandoPrincipal = comandoPrincipal;
        this.parametros = parametros;
    }

    public ComandosValidos getComandoPrincipal() {
        return comandoPrincipal;
    }

    public String getParametros() {
        return parametros;
    }

    public boolean executar(){ // TODO criar classe Resultado
        return comandoPrincipal.executar(parametros);
    }
}
