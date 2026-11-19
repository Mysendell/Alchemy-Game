package io.github.mysendell.interacao;

import com.google.gson.annotations.SerializedName;
import io.github.mysendell.Main;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.ILocal;
import io.github.mysendell.mapa.Mapa;
import io.github.mysendell.mapa.Sala;
import io.github.mysendell.mapa.objeto.Objeto;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

/**
 * Representa um comando executável
 */
public enum ComandosValidos {
    @SerializedName("comando.ir")
    IR{
        @Override
        public ResultadoSimples executar(@Nullable String parametros, @NonNull Jogador jogador, @NonNull Mapa mapa) {
            if(parametros == null){
                return new ResultadoSimples("!{resultado.parametros.faltando}!" + 1, false);
            }

            String direcao = Main.getLinguagem().getDirecao(parametros);

            if (direcao == null)
                return new ResultadoSimples("resultado.ir.saida.falha", false);

            Resultado<Sala> novoLocal = jogador.getLocalAtual().acharSaida(direcao);
            if (!novoLocal.sucediu()) {
                if(novoLocal.getValor() == null)
                    return new ResultadoSimples("!{resultado.ir.saida.fechada}!\n" + novoLocal.getMensagem(), false);
                else
                    return new ResultadoSimples("resultado.ir.saida.falha", false);
            }

            mapa.moverJogador(jogador, novoLocal.getValor());
            String mensagem = "!{resultado.ir.sucesso}!\n";
            if(!novoLocal.getMensagem().isEmpty())
                mensagem += novoLocal.getMensagem() + "\n";
            mensagem += jogador.getLocalAtual().descricaoCompleta();

            return new ResultadoSimples(mensagem, true);
        }
    },

    @SerializedName("comando.observar")
    OBSERVAR{
        @Override
        public ResultadoSimples executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            if(parametros == null)
                return new ResultadoSimples("!{resultado.observar}! " + jogador.getLocalAtual().descricaoCompleta(), true);

            Linguagem linguagem = Main.getLinguagem();

            Sala sala = jogador.getLocalAtual();
            String parametroTraduzido = linguagem.getEntrada(parametros);
            if(parametroTraduzido == null) return new ResultadoSimples("resultado.observar.falha", false);

            ILocal local = sala.getSaida(parametroTraduzido);
            if(local != null){
                if(local.estaAberta())
                    return new ResultadoSimples("resultado.observar.aberto", true);
                else
                    return new ResultadoSimples(local.descricaoCompleta(), true);
            }

            Item item = sala.getInventario().getItem(parametroTraduzido);
            if(item != null)
                return new ResultadoSimples(item.descricaoCompleta(), true);

            Objeto objeto = sala.getObjeto(parametroTraduzido);
            if(objeto != null)
                return new ResultadoSimples(objeto.getDescricao(), true);

            return new ResultadoSimples("resultado.observar.falha", false);
        }
    },

    @SerializedName("comando.inventario")
    INVENTARIO{
        @Override
        public ResultadoSimples executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            return new ResultadoSimples("!{resultado.inventario}!\n" + jogador.getMochila().toString(), true);
        }
    },
    @SerializedName("comando.pegar")
    PEGAR{
        @Override
        public ResultadoSimples executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            if(parametros == null){
                return new ResultadoSimples("!{resultado.parametros.faltando}!" + 1, false);
            }
            String itemCodigo = Main.getLinguagem().getItem(parametros);
            if(itemCodigo == null){
                return new ResultadoSimples("resultado.inventario.inexistente", false);
            }
            Item item = jogador.getLocalAtual().getInventario().getItem(itemCodigo);
            if(item == null){
                return new ResultadoSimples("resultado.inventario.inexistente", false);
            }
            if(jogador.getMochila().adicionarItem(item)) {
                jogador.getLocalAtual().getInventario().removeItem(item);
                return new ResultadoSimples("resultado.pegar.sucesso", true);
            }
            else
                return new ResultadoSimples("resultado.inventario.espaco", false);
        }
    },
    @SerializedName("comando.largar")
    LARGAR{
        @Override
        public ResultadoSimples executar(@Nullable String parametros, @NonNull Jogador jogador, @Nullable Mapa mapa) {
            if(parametros == null){
                return new ResultadoSimples("!{resultado.parametros.faltando}!" + 1, false);
            }
            String itemCodigo = Main.getLinguagem().getItem(parametros);
            if(itemCodigo == null){
                return new ResultadoSimples("resultado.inventario.inexistente", false);
            }
            Item item = jogador.getMochila().getItem(itemCodigo);
            if(item == null){
                return new ResultadoSimples("resultado.inventario.inexistente", false);
            }
            if(jogador.getLocalAtual().getInventario().adicionarItem(item)) {
                jogador.getMochila().removeItem(item);
                return new ResultadoSimples("resultado.largar.sucesso", true);
            }
            else
                return new ResultadoSimples("resultado.inventario.espaco", false);
        }
    },
    @SerializedName("comando.usar")
    USAR{
        @Override
        public ResultadoSimples executar(@Nullable String parametros, @NonNull Jogador jogador, @NonNull Mapa mapa) {
            if(parametros == null)
                return new ResultadoSimples("!{resultado.parametros.faltando}!" + 1, false);
            String[] parametrosSeparados = parametros.split(" ");

            Linguagem linguagem = Main.getLinguagem();

            Sala sala = jogador.getLocalAtual();
            String parametroTraduzido = linguagem.getEntrada(parametrosSeparados[0]);
            if(parametroTraduzido == null) return new ResultadoSimples("resultado.observar.falha", false);
            String codigoItem = null;
            if(parametrosSeparados.length == 2)
                codigoItem = linguagem.getItem(parametrosSeparados[1]);

            Objeto objeto = sala.getObjeto(parametroTraduzido);
            if(objeto != null)
                return objeto.usarItem(mapa, jogador, codigoItem);

            if(codigoItem == null)
                return new ResultadoSimples("!{resultado.parametros.faltando}!" + 2, false);
            ILocal local = sala.getSaida(parametroTraduzido);
            if(local != null){
                return local.usarItem(codigoItem);
            }



            return new ResultadoSimples("resultado.usar.falha", false);
        }
    };

    public abstract ResultadoSimples executar(String parametros, Jogador jogador, Mapa mapa);
}
