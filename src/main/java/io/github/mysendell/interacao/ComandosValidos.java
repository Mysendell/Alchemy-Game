package io.github.mysendell.interacao;

public enum ComandosValidos {
    IR((parametros) -> {
        return true;
    });

    private final ComandoFuncao funcao;

    ComandosValidos(ComandoFuncao funcao){
        this.funcao = funcao;
    }

    public boolean executar(String parametros){
        return funcao.executar(parametros);
    }
}
