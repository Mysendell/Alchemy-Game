package io.github.mysendell.mapa;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import io.github.mysendell.item.Item;
import io.github.mysendell.item.ItemControlador;
import io.github.mysendell.jogador.Jogador;
import io.github.mysendell.mapa.objeto.Alavanca;
import org.jspecify.annotations.NonNull;

import java.io.*;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Representa o Mapa a ser utilizada no jogo, os locais são armazenados em um {@code Map<String, ILocal>}
 * <br>
 * Instancias dessa classe representam um mapa specífico e não devem ser armazenadas fora da classe Main
 * @see ILocal
 */
public class Mapa {
    public static final String objetosKey = "objetos";
    private final Map<String, ILocal> locaisMap = new HashMap<>();
    private Sala inicio;

    private final String salasKey = "salas";
    private final String tiposKey = "tipo";
    private final String inicioKey = "inicio";
    private final String transicoesKey = "transicoes";
    private final String direcao1Key = "direcaoIda";
    private final String direcao2Key = "direcaoVolta";
    private final String paraKey = "para";
    private final String itensKey = "itens";
    private final String bidirecionalKey = "bidirecional";
    private final String portaKey = "porta";


    public Mapa(ItemControlador itemControlador) throws IOException, InvalidMapException {
        inicializarMapa("mapaBase", "objetosBase", itemControlador);
    }
    public Mapa(String mapaString, ItemControlador itemControlador) throws IOException, InvalidMapException {
        inicializarMapa(mapaString, "objetosBase", itemControlador);
    }
    public Mapa(String mapaString, String objetoString, ItemControlador itemControlador) throws IOException, InvalidMapException {
        inicializarMapa(mapaString, objetoString, itemControlador);
    }

    /**
     * Carrega o arquivo Json contendo o mapa, inicializando todas as salas
     * @param mapaString o nome do arquivo a ser carregado
     * @throws FileNotFoundException caso o arquivo não exista
     */
    private void inicializarMapa(String mapaString, String objetoString, ItemControlador itemControlador) throws IOException, InvalidMapException {
        try (InputStream arquivoMapa = getClass().getResourceAsStream("/mapa/"+mapaString + ".json")) {
            if (arquivoMapa == null)
                throw new FileNotFoundException();
            JsonReader readerMapa = new JsonReader(new InputStreamReader(arquivoMapa));
            JsonObject mapaJson = JsonParser.parseReader(readerMapa).getAsJsonObject();

            try (InputStream arquivoObjetos = getClass().getResourceAsStream("/mapa/" + objetoString + ".json")) {
                if (arquivoObjetos == null)
                    throw new FileNotFoundException();
                JsonReader readerObjetos = new JsonReader(new InputStreamReader(arquivoObjetos));
                JsonObject objetosJson = JsonParser.parseReader(readerObjetos).getAsJsonObject();
                instanciaSalas(itemControlador, mapaJson, objetosJson);
            }

            instanciarTransicoes(mapaJson);

            inicio = (Sala) getLocal(mapaJson.get(inicioKey).getAsString());
        }
    }

    private void instanciaSalas(ItemControlador itemControlador, @NonNull JsonObject mapaJson, @NonNull JsonObject objetosJson) throws InvalidMapException{
        JsonArray locaisJson = mapaJson.getAsJsonArray(salasKey);
        if(locaisJson == null)
            throw new InvalidMapException("Campo salas não existe");
        Gson gson = new Gson();
        for(JsonElement localJEl : locaisJson){
            JsonObject localJObj = localJEl.getAsJsonObject();
            JsonElement tipo = localJObj.get(tiposKey);
            if(tipo == null)
                throw new InvalidMapException("Salas não contem tipo");
            switch (tipo.getAsInt()){
                case 1 -> {
                    Sala sala = gson.fromJson(localJObj, Sala.class);
                    adicionarLocal(sala);
                    JsonArray itemsArray = localJObj.getAsJsonArray(itensKey);
                    if(itemsArray != null)
                        for(JsonElement itemJEl : itemsArray){
                            Item item = itemControlador.getItem(itemJEl.getAsString());
                            sala.getInventario().adicionarItem(item);
                        }
                    JsonArray objetosArray = localJObj.getAsJsonArray(objetosKey);
                    if(objetosArray != null)
                        instanciarObjetos(sala, objetosArray, objetosJson);
                }
                case 2 -> {  // TODO more compact way to start doors
                    PortaSimples portaSimples = gson.fromJson(localJObj, PortaSimples.class);
                    adicionarLocal(portaSimples);
                }
            }
        }
    }

    private void instanciarTransicoes(@NonNull JsonObject mapaJson) throws InvalidMapException{
        JsonObject transicoes = mapaJson.getAsJsonObject(transicoesKey);
        if(transicoes == null)
            throw new InvalidMapException("Campo transicoes não existe");
        Set<String> transicoesKeys = transicoes.keySet();
        try {
            for(String transicoesKey : transicoesKeys){
                Sala local = (Sala) getLocal(transicoesKey);
                for(JsonElement transicaoEl : transicoes.getAsJsonArray(transicoesKey)){
                    JsonObject transicaoObj = transicaoEl.getAsJsonObject();
                    if(transicaoObj.get(bidirecionalKey).getAsBoolean()){
                        String direcao1 = transicaoObj.get(direcao1Key).getAsString();
                        String direcao2 = transicaoObj.get(direcao2Key).getAsString();
                        Sala para = (Sala) getLocal(transicaoObj.get(paraKey).getAsString());

                        if(transicaoObj.has(portaKey)) {
                            PortaSimples porta = (PortaSimples) getLocal(transicaoObj.get(portaKey).getAsString());
                            local.adicionarSaida(direcao1, porta);
                            para.adicionarSaida(direcao2, porta);
                            porta.setTransicoes(direcao1, para, direcao2, local);
                        }
                        else{
                            local.adicionarSaida(direcao1, para);
                            para.adicionarSaida(direcao2, local);
                        }
                    }
                    else {
                        String direcao = transicaoObj.get(direcao1Key).getAsString();
                        ILocal para = getLocal(transicaoObj.get(paraKey).getAsString());
                        local.adicionarSaida(direcao, para);
                    }
                }
            }
        } catch (NullPointerException e) {
            throw new InvalidMapException("erro.mapa.formato");
        }
    }

    private void instanciarObjetos(@NonNull Sala sala, @NonNull JsonArray objetosSalaArray, @NonNull JsonObject objetosJObj){
        Gson gson = new Gson();
        for(JsonElement objCodigo : objetosSalaArray){
            JsonObject objetoJObj = objetosJObj.getAsJsonObject(objCodigo.getAsString());
            if(objetoJObj == null) continue;
            switch (objetoJObj.get(tiposKey).getAsString()){
                case "alavanca" -> sala.adicionarObjeto(objCodigo.getAsString(), gson.fromJson(objetoJObj, Alavanca.class));
            }
        }
    }

    /**
     * Trata o movimento do jogador entre dois locais
     * @param jogador O jogador a ser movido
     * @param destino O local de destino
     */
    public void moverJogador(Jogador jogador, Sala destino){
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

    public Sala getInicio() {
        return inicio;
    }
}
