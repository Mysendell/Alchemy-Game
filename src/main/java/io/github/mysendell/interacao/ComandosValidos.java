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
    IR{
        @Override
        public Resultado executar(String parametros) {
            String direcao = Main.getLinguagem().getDirecao(parametros);

            if (direcao == null)
                return new Resultado("resultado.ir.saidaFalha", false, false);

            Jogador jogador = Main.getJogador();
            ILocal novoLocal = jogador.getLocalAtual().getSaida(direcao);

            if (novoLocal == null)
                return new Resultado("resultado.ir.saidaFalha", false, false);
            if (!novoLocal.estaAberta())
                return new Resultado("resultado.ir.saidaFechada", false, false);

            Main.getMapa().moverJogador(jogador, novoLocal);

            return new Resultado("resultado.ir.sucesso", false, true);
        }
    },

    @SerializedName("comando.observar")
    OBSERVAR{
        @Override
        public Resultado executar(String parametros) {
            return new Resultado(Main.getJogador().getLocalAtual().getDescricao(), false, true);
        }
    };

    public abstract Resultado executar(String parametros);
}
