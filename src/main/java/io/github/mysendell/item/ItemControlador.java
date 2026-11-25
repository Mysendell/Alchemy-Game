package io.github.mysendell.item;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * Gerencia os itens espalhados pelo jogo
 */
public class ItemControlador {
    private final Map<String, Item> itens;

    public ItemControlador() throws FileNotFoundException {
        this("mapaBase");
    }
    public ItemControlador(String codigoItens) throws FileNotFoundException {
        itens = new HashMap<>();
        URL nomeArquivo = getClass().getResource("/item/"+codigoItens + ".json");
        if(nomeArquivo == null)
            throw new FileNotFoundException();
        JsonReader reader = new JsonReader(new FileReader(nomeArquivo.getFile()));
        JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();
        Gson gson = new Gson();

        for(JsonElement itemJEl : jsonArray) {
            Item item = gson.fromJson(itemJEl, Item.class);
            adicionarItem(item);
        }
    }

    public void adicionarItem(Item item){
        itens.put(item.getCodigo(), item);
    }

    public Item getItem(String codigo){
        return itens.get(codigo);
    }
}
