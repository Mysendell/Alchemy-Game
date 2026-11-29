package io.github.mysendell.item;

import io.github.mysendell.Main;
import io.github.mysendell.alchemia.CompostoAlchemico;
import io.github.mysendell.interacao.Resultado;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.linguagem.Linguagem;
import io.github.mysendell.mapa.Sala;
import io.github.mysendell.mapa.objeto.Objeto;
import io.github.mysendell.mapa.objeto.ObjetoInventario;

public class InventarioHelper {
    public static Resultado<Item> getItem(Inventario inventario, String entrada, Linguagem linguagem){
        String itemCodigo = linguagem.getItem(entrada);
        Item item = inventario.getItem(itemCodigo);
        if(item == null) {
            item = Main.getItemControlador().getItem(entrada); // Items compostos
            if(item == null)
                return new Resultado<>("resultado.inventario.item.inexistente", false);
        }
        return new Resultado<>("resultado.inventario.sucesso", true, item);
    }
    public static Resultado<ObjetoInventario> getObjetoInventario(Sala sala, String entrada, Linguagem linguagem){
        String objetoCodigo = linguagem.getObjeto(entrada);
        Objeto objeto = sala.getObjeto(objetoCodigo);
        if(objeto == null)
            return new Resultado<>("resultado.inventario.objeto.inexistente", false);
        if(objeto instanceof ObjetoInventario objetoInventario)
            return new Resultado<>("resultado.inventario.sucesso", true, objetoInventario);
        else
            return new Resultado<>("resultado.inventario.objeto.invalido", false);
    }

    public static ResultadoSimples novoItemComposto(Inventario inventario, Inventario mochila, CompostoAlchemico compostoAlchemico){
        String codigo = Main.getItemControlador().getCompostoId();
        String nome = compostoAlchemico.getNome();
        Item itemComposto = new Item(nome, "composto.desc", 1, codigo, compostoAlchemico, null);
        for(Item item : inventario.getItens().values()){
            if(!mochila.adicionarItem(item))
                return new ResultadoSimples("!{resultado.inventario.espaco}!", false);
            inventario.removeItem(item);
        }
        if(!mochila.adicionarItem(itemComposto))
            return new ResultadoSimples("!{resultado.inventario.espaco}!", false);
        return new ResultadoSimples("!{resultado.alchemia.criado}!", true);
    }
}
