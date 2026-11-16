package io.github.mysendell.interacao;

import com.google.gson.annotations.SerializedName;
import io.github.mysendell.Main;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.ILocal;
import io.github.mysendell.mapa.Mapa;
import io.github.mysendell.mapa.Sala;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Representa um comando executável
 */
public enum ComandosValidos {
    @SerializedName("comando.ir")
    IR{
        @Override
        public Resultado executar(@Nullable String parametros, @NonNull Jogador jogador, @NonNull Mapa mapa) {
            if(parametros == null){
                return new Resultado("!{resultado.parametros.faltando}!" + 1, false, false);
            }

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
            return new Resultado("!{resultado.observar}! " + jogador.getLocalAtual().descricaoCompleta(), false, true);
        }
    },

    @SerializedName("comando.inventario")
    INVENTARIO{
        @Override
        public Resultado executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            return new Resultado("!{resultado.inventario}!\n" + jogador.getMochila().toString(), false, true);
        }
    },
    @SerializedName("comando.pegar")
    PEGAR{
        @Override
        public Resultado executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            if(parametros == null){
                return new Resultado("!{resultado.parametros.faltando}!" + 1, false, false);
            }
            String itemCodigo = Main.getLinguagem().getItem(parametros);
            if(itemCodigo == null){
                return new Resultado("resultado.inventario.inexistente", false, false);
            }
            Item item = ((Sala) jogador.getLocalAtual()).getInventario().getItem(itemCodigo);
            if(item == null){
                return new Resultado("resultado.inventario.inexistente", false, false);
            }
            if(jogador.getMochila().adicionarItem(item)) {
                ((Sala) jogador.getLocalAtual()).getInventario().removeItem(item);
                return new Resultado("resultado.pegar.sucesso", false, true);
            }
            else
                return new Resultado("resultado.inventario.espaco", false, false);
        }
    },
    @SerializedName("comando.largar")
    LARGAR{
        @Override
        public Resultado executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            if(parametros == null){
                return new Resultado("!{resultado.parametros.faltando}!" + 1, false, false);
            }
            String itemCodigo = Main.getLinguagem().getItem(parametros);
            if(itemCodigo == null){
                return new Resultado("resultado.inventario.inexistente", false, false);
            }
            Item item = jogador.getMochila().getItem(itemCodigo);
            if(item == null){
                return new Resultado("resultado.inventario.inexistente", false, false);
            }
            if(((Sala) jogador.getLocalAtual()).getInventario().adicionarItem(item)) {
                jogador.getMochila().removeItem(item);
                return new Resultado("resultado.largar.sucesso", false, true);
            }
            else
                return new Resultado("resultado.inventario.espaco", false, false);
        }
    };

    public abstract Resultado executar(String parametros, Jogador jogador, Mapa mapa);
}
