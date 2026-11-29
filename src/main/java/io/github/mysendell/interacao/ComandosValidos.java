package io.github.mysendell.interacao;

import com.google.gson.annotations.SerializedName;
import io.github.mysendell.Main;
import io.github.mysendell.item.Inventario;
import io.github.mysendell.item.InventarioHelper;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.ILocal;
import io.github.mysendell.mapa.Mapa;
import io.github.mysendell.mapa.Sala;
import io.github.mysendell.mapa.objeto.Objeto;
import io.github.mysendell.mapa.objeto.ObjetoInventario;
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
            if(item == null)
                item = jogador.getMochila().getItem(parametroTraduzido);
            if(item != null)
                return new ResultadoSimples(item.descricaoCompleta(), true);

            Objeto objeto = sala.getObjeto(parametroTraduzido);
            if(objeto != null)
                return new ResultadoSimples(objeto.descricaoLonga(), true);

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
            String[] parametrosSeparados = parametros.split(" ");
            Linguagem linguagem = Main.getLinguagem();

            Inventario inventario;
            Sala sala = jogador.getLocalAtual();
            if(parametrosSeparados.length == 2){
                Resultado<ObjetoInventario> objetoResultado;
                objetoResultado = InventarioHelper.getObjetoInventario(sala, parametrosSeparados[1], linguagem);
                if(!objetoResultado.sucediu()) return new ResultadoSimples(objetoResultado.getMensagem(), false);
                inventario = objetoResultado.getValor().getInventario();
            }
            else
                inventario = jogador.getLocalAtual().getInventario();

            Resultado<Item> itemResultado = InventarioHelper.getItem(inventario, parametrosSeparados[0], linguagem);
            if(!itemResultado.sucediu()) return new ResultadoSimples(itemResultado.getMensagem(), false);
            Item item = itemResultado.getValor();

            if(jogador.getMochila().adicionarItem(item)) {
                inventario.removeItem(item);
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
            String[] parametrosSeparados = parametros.split(" ");
            Linguagem linguagem = Main.getLinguagem();

            Resultado<Item> itemResultado = InventarioHelper.getItem(jogador.getMochila(), parametrosSeparados[0], linguagem);
            if(!itemResultado.sucediu()) return new ResultadoSimples(itemResultado.getMensagem(), false);
            Item item = itemResultado.getValor();

            Inventario inventario;
            Sala sala = jogador.getLocalAtual();
            if(parametrosSeparados.length == 2){
                Resultado<ObjetoInventario> objetoResultado;
                objetoResultado = InventarioHelper.getObjetoInventario(sala, parametrosSeparados[1], linguagem);
                if(!objetoResultado.sucediu()) return new ResultadoSimples(objetoResultado.getMensagem(), false);
                inventario = objetoResultado.getValor().getInventario();
            }
            else{
                inventario = sala.getInventario();
            }
            if(inventario.adicionarItem(item)) {
                jogador.getMochila().removeItem(item);
                return new ResultadoSimples("resultado.inventario.sucesso", true);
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

            Objeto objeto = sala.getObjeto(parametroTraduzido);
            if(objeto != null && parametrosSeparados.length == 1)
                return objeto.executar(mapa, jogador);


            if(parametrosSeparados.length == 2) {
                Resultado<Item> itemResultado= InventarioHelper.getItem(jogador.getMochila(), parametrosSeparados[1], linguagem);
                if (!itemResultado.sucediu()) return new ResultadoSimples(itemResultado.getMensagem(), false);

                if(objeto != null)
                    return objeto.usarItem(mapa, jogador, itemResultado.getValor());

                ILocal local = sala.getSaida(parametroTraduzido);
                if (local != null) {
                    return local.usarItem(itemResultado.getValor());
                }
            }

            return new ResultadoSimples("resultado.usar.falha", false);
        }
    },

    @SerializedName("comando.sair")
    SAIR{
        @Override
        public ResultadoSimples executar(String parametros, Jogador jogador, Mapa mapa) {
            Main.sair();
            return new ResultadoSimples("!{resultado.saindo}!", true);
        }
    },

    @SerializedName("comando.menu")
    MENU{
        @Override
        public ResultadoSimples executar(String parametros, Jogador jogador, Mapa mapa) {
            Main.irMenu();
            return new ResultadoSimples("!{resultado.menu}!", true);
        }
    },

    @SerializedName("comando.limpar")
    LIMPAR{
        @Override
        public ResultadoSimples executar(String parametros, Jogador jogador, Mapa mapa) {
            Main.limpar();
            return new ResultadoSimples("", true);
        }
    },

    @SerializedName("comando.ajuda")
    AJUDA{
        @Override
        public ResultadoSimples executar(String parametros, Jogador jogador, Mapa mapa) {
            StringBuilder ajuda = new StringBuilder();
            String[] comandos = Main.getLinguagem().getAllCommandos();
            for(String comando : comandos)
                ajuda.append("!{").append(comando).append("}! |");
            ajuda.deleteCharAt(ajuda.length()-1);
            return new ResultadoSimples(ajuda.toString(), true);
        }
    };


    public abstract ResultadoSimples executar(String parametros, Jogador jogador, Mapa mapa);
}
