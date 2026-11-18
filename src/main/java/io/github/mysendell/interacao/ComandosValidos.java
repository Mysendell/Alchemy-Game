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
        public ResultadoSimple executar(@Nullable String parametros, @NonNull Jogador jogador, @NonNull Mapa mapa) {
            if(parametros == null){
                return new ResultadoSimple("!{resultado.parametros.faltando}!" + 1, false);
            }

            String direcao = Main.getLinguagem().getDirecao(parametros);

            if (direcao == null)
                return new ResultadoSimple("resultado.ir.saida.falha", false);

            Resultado<Sala> novoLocal = jogador.getLocalAtual().getSaida(direcao);
            if (!novoLocal.sucediu()) {
                if(novoLocal.getValor() == null)
                    return new ResultadoSimple("!{resultado.ir.saida.fechada}!\n" + novoLocal.getMensagem(), false);
                else
                    return new ResultadoSimple("resultado.ir.saida.falha", false);
            }

            mapa.moverJogador(jogador, novoLocal.getValor());
            String mensagem = "!{resultado.ir.sucesso}!\n";
            if(!novoLocal.getMensagem().isEmpty())
                mensagem += novoLocal.getMensagem() + "\n";
            mensagem += jogador.getLocalAtual().descricaoCompleta();

            return new ResultadoSimple(mensagem, true);
        }
    },

    @SerializedName("comando.observar")
    OBSERVAR{
        @Override
        public ResultadoSimple executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            return new ResultadoSimple("!{resultado.observar}! " + jogador.getLocalAtual().descricaoCompleta(), true);
        }
    },

    @SerializedName("comando.inventario")
    INVENTARIO{
        @Override
        public ResultadoSimple executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            return new ResultadoSimple("!{resultado.inventario}!\n" + jogador.getMochila().toString(), true);
        }
    },
    @SerializedName("comando.pegar")
    PEGAR{
        @Override
        public ResultadoSimple executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            if(parametros == null){
                return new ResultadoSimple("!{resultado.parametros.faltando}!" + 1, false);
            }
            String itemCodigo = Main.getLinguagem().getItem(parametros);
            if(itemCodigo == null){
                return new ResultadoSimple("resultado.inventario.inexistente", false);
            }
            Item item = jogador.getLocalAtual().getInventario().getItem(itemCodigo);
            if(item == null){
                return new ResultadoSimple("resultado.inventario.inexistente", false);
            }
            if(jogador.getMochila().adicionarItem(item)) {
                jogador.getLocalAtual().getInventario().removeItem(item);
                return new ResultadoSimple("resultado.pegar.sucesso", true);
            }
            else
                return new ResultadoSimple("resultado.inventario.espaco", false);
        }
    },
    @SerializedName("comando.largar")
    LARGAR{
        @Override
        public ResultadoSimple executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            if(parametros == null){
                return new ResultadoSimple("!{resultado.parametros.faltando}!" + 1, false);
            }
            String itemCodigo = Main.getLinguagem().getItem(parametros);
            if(itemCodigo == null){
                return new ResultadoSimple("resultado.inventario.inexistente", false);
            }
            Item item = jogador.getMochila().getItem(itemCodigo);
            if(item == null){
                return new ResultadoSimple("resultado.inventario.inexistente", false);
            }
            if(jogador.getLocalAtual().getInventario().adicionarItem(item)) {
                jogador.getMochila().removeItem(item);
                return new ResultadoSimple("resultado.largar.sucesso", true);
            }
            else
                return new ResultadoSimple("resultado.inventario.espaco", false);
        }
    };

    public abstract ResultadoSimple executar(String parametros, Jogador jogador, Mapa mapa);
}
