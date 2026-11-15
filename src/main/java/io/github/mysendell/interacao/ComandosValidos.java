package io.github.mysendell.interacao;

import com.google.gson.annotations.SerializedName;
import io.github.mysendell.Main;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.ILocal;

/**
 * Representa um comando executável
 */
public enum ComandosValidos {
    @SerializedName("comando.ir")
    IR((parametros) -> {
        String direcao = Main.getLinguagem().getDirecao(parametros);

        if(direcao == null)
            return new Resultado("resultado.ir.saidaFalha", false, false);

        Jogador jogador = Main.getJogador();
        ILocal novoLocal = jogador.getLocalAtual().getSaida(direcao);

        if(novoLocal == null)
            return new Resultado("resultado.ir.saidaFalha", false, false);
        if(!novoLocal.estaAberta())
            return new Resultado("resultado.ir.saidaFechada", false, false);

        Main.getMapa().moverJogador(jogador, novoLocal);

        return new Resultado("resultado.ir.sucesso", false, true);
    }),

    @SerializedName("comando.observar")
    OBSERVAR((parametros) -> new Resultado(Main.getJogador().getLocalAtual().getDescricao(), false, true));

    /**
     * Variável do tipo {@code ComandoFuncao} que contém a funcionalidade do comando
     * @see ComandoFuncao
     */
    private final ComandoFuncao funcao;

    ComandosValidos(ComandoFuncao funcao){
        this.funcao = funcao;
    }

    public Resultado executar(String parametros){
        return funcao.executar(parametros);
    }
}
