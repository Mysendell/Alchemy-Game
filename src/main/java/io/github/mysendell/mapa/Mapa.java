package io.github.mysendell.mapa;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import io.github.mysendell.item.Item;
import io.github.mysendell.jogador.Jogador;
import org.jspecify.annotations.NonNull;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static io.github.mysendell.Main.basePath;

/**
 * Representa o Mapa a ser utilizada no jogo, os locais são armazenados em um {@code Map<String, ILocal>}
 * <br>
 * Instancias dessa classe representam um mapa specífico e não devem ser armazenadas fora da classe Main
 * @see ILocal
 */
public class Mapa {
    private final Map<String, ILocal> locaisMap = new HashMap<>();
    private ILocal inicio;

    private final String salasKey = "salas";
    private final String itemsKey = "items";
    private final String tiposKey = "tipo";
    private final String inicioKey = "inicio";
    private final String transicoesKey = "transicoes";
    private final String direcaoKey = "direcao";
    private final String paraKey = "para";


    public Mapa() throws FileNotFoundException {
        inicializarMapa("mapaBase");
    }
    public Mapa(String mapaString) throws FileNotFoundException {
        inicializarMapa(mapaString);
    }

    /**
     * Carrega o arquivo Json contendo o mapa, inicializando todas as salas
     * @param mapaString o nome do arquivo a ser carregado
     * @throws FileNotFoundException caso o arquivo não exista
     */
    private void inicializarMapa(String mapaString) throws FileNotFoundException {
        InputStream inputStream = getClass().getResourceAsStream("/mapa/" + mapaString + ".json");
        if (inputStream == null) {
            throw new FileNotFoundException("Arquivo de mapa não encontrado no classpath: /mapa/" + mapaString + ".json");
        }
        JsonReader reader = new JsonReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        JsonObject mapaJson = JsonParser.parseReader(reader).getAsJsonObject();
        JsonArray locaisJson = mapaJson.getAsJsonArray(salasKey);
        Gson gson = new Gson();

        // Instancia as salas
        for(JsonElement localJEl : locaisJson){
            JsonObject LocalJObj = localJEl.getAsJsonObject();
            JsonArray itemsJson = LocalJObj.getAsJsonArray(itemsKey);
            switch (LocalJObj.get(tiposKey).getAsInt()){
                case 1 -> {
                    Sala sala = gson.fromJson(LocalJObj, Sala.class);
                    adicionarLocal(sala);

                    for(JsonElement itemsJEl : itemsJson){
                        Item item = gson.fromJson(itemsJEl, Item.class);
                        sala.getInventario().adicionarItem(item);
                    }
                }
            }
        }

        // Adiciona as transições
        JsonObject transicoes = mapaJson.getAsJsonObject(transicoesKey);
        Set<String> transicoesKeys = transicoes.keySet();
        for(String transicoesKey : transicoesKeys){
            ILocal local = getLocal(transicoesKey);
            for(JsonElement transicaoEl : transicoes.getAsJsonArray(transicoesKey)){
                JsonObject transicaoObj = transicaoEl.getAsJsonObject();
                String direcao = transicaoObj.get(direcaoKey).getAsString();
                ILocal para = getLocal(transicaoObj.get(paraKey).getAsString());
                local.adicionarSaida(direcao, para);
            }
        }

        inicio = getLocal(mapaJson.get(inicioKey).getAsString());
    }

    /**
     * Trata o movimento do jogador entre dois locais
     * @param jogador O jogador a ser movido
     * @param destino O local de destino
     */
    public void moverJogador(Jogador jogador, ILocal destino){
        jogador.setLocalAtual(destino);
    }

    /**         
     * Adiciona um novo local ao mapa
     * @param local o local a ser adicionado
     */
    public void adicionarLocal(@NonNull ILocal local){
        locaisMap.put(local.getCodigo(), local);
    }

    /**
     * Remove um local do mapa
     * @param local o local a ser removido
     */
    public void removerLocal(@NonNull ILocal local){
        locaisMap.remove(local.getCodigo());
    }

    public ILocal getLocal(@NonNull String codigo){
        return locaisMap.get(codigo);
    }

    public ILocal getInicio() {
        return inicio;
    }
}
