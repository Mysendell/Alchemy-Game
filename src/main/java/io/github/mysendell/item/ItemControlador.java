package io.github.mysendell.item;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import io.github.mysendell.ArquivoHelper;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Gerencia os itens espalhados pelo jogo
 */
public class ItemControlador {
    private final Map<String, Item> itens;
    private int compostoId = 0;

    public ItemControlador() throws IOException {
        this("mapaBase");
    }

    public ItemControlador(String codigoItens) throws IOException {
        itens = new HashMap<>();
        JsonReader reader = ArquivoHelper.lerJson("/item/", codigoItens + ".json");
        JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();
        Gson gson = new Gson();

        for (JsonElement itemJEl : jsonArray) {
            Item item = gson.fromJson(itemJEl, Item.class);
            adicionarItem(item);
        }

    }

    public void adicionarItem(Item item) {
        itens.put(item.getCodigo(), item);
    }

    public Item getItem(String codigo) {
        return itens.get(codigo);
    }

    public String getCompostoId(){
        ++compostoId;
        return "CMPST-"+compostoId;
    }
}
