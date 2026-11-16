package io.github.mysendell.interacao;

import com.google.gson.annotations.SerializedName;
import io.github.mysendell.Main;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.ILocal;
import io.github.mysendell.mapa.Mapa;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Representa um comando executável
 */
public enum ComandosValidos {
    @SerializedName("comando.ir")
    IR{
        @Override
        public Resultado executar(@NonNull String parametros, @NonNull Jogador jogador, @NonNull Mapa mapa) {
            String direcao = Main.getLinguagem().getDirecao(parametros);

            if (direcao == null)
                return new Resultado("resultado.ir.saida.falha", false, false);

            ILocal novoLocal = jogador.getLocalAtual().getSaida(direcao);

            if (novoLocal == null)
                return new Resultado("resultado.ir.saida.falha", false, false);
            if (!novoLocal.estaAberta())
                return new Resultado("resultado.ir.saida.fechada", false, false);

            mapa.moverJogador(jogador, novoLocal);

            return new Resultado("!{resultado.ir.sucesso}!\n" + jogador.getLocalAtual().descricaoCompleta(), false, true);
        }
    },

    @SerializedName("comando.observar")
    OBSERVAR{
        @Override
        public Resultado executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            return new Resultado("!{salas.observar}! " + jogador.getLocalAtual().descricaoCompleta(), false, true);
        }
    };

    public abstract Resultado executar(String parametros, Jogador jogador, Mapa mapa);
}
