package io.github.mysendell.item;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;

import java.io.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * Gerencia os itens espalhados pelo jogo
 */
public class ItemControlador {
    private final Map<String, Item> itens;

    public ItemControlador() throws IOException {
        this("mapaBase");
    }
    public ItemControlador(String codigoItens) throws IOException {
        itens = new HashMap<>();
        try (InputStream nomeArquivo = getClass().getResourceAsStream("/item/"+codigoItens + ".json")) {
            if (nomeArquivo == null)
                throw new FileNotFoundException();
            JsonReader reader = new JsonReader(new InputStreamReader(nomeArquivo));
            JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();
            Gson gson = new Gson();

            for (JsonElement itemJEl : jsonArray) {
                Item item = gson.fromJson(itemJEl, Item.class);
                adicionarItem(item);
            }
        }
    }

    public void adicionarItem(Item item){
        itens.put(item.getCodigo(), item);
    }

    public Item getItem(String codigo){
        return itens.get(codigo);
    }
}
