package io.github.mysendell.interacao;

import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Representa um comando digitado pelo usuario
 */
public class Comando {
    /**
     * Um enum do tipo {@code ComandosValidos} que contém o comando principal
     * @see ComandosValidos
     */
    ComandosValidos comandoPrincipal;
    /**
     * Os parametros desse comando
     */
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

    /**
     * Executa a função do comando principal
     * @return o {@code Resultado} do comando
     * @see ComandosValidos
     * @see Resultado
     */
    public ResultadoSimples executar(Jogador jogador, Mapa mapa){
        return comandoPrincipal.executar(parametros, jogador, mapa);
    }
}
