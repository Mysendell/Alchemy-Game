package io.github.mysendell.item;

import io.github.mysendell.Main;
import io.github.mysendell.interacao.Resultado;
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
}
