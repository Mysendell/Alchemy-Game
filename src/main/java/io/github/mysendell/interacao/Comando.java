package io.github.mysendell.interacao;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Comando {
    ComandosValidos comandoPrincipal;
    String parametros;

    public Comando(@NonNull ComandosValidos comandoPrincipal, @Nullable String parametros) {
        this.comandoPrincipal = comandoPrincipal;
        this.parametros = parametros;
    }

    public ComandosValidos getComandoPrincipal() {
        return comandoPrincipal;
    }

    public @Nullable String getParametros() {
        return parametros;
    }

    public Resultado executar(){
        return comandoPrincipal.executar(parametros);
    }
}
