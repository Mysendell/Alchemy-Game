package io.github.mysendell.mapa;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import io.github.mysendell.jogador.Jogador;
import org.jspecify.annotations.NonNull;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static io.github.mysendell.Main.basePath;


public class Mapa {
    private final Map<String, ILocal> locaisMap = new HashMap<>();
    private ILocal inicio;

    private final String salasKey = "salas";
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

    private void inicializarMapa(){
        /*Sala salaA = new Sala("SalaA", "Esta sala contém um A", "SalaA");
        Sala salaB = new Sala("SalaB", "Esta sala contém um B", "SalaB");

        salaA.adicionarSaida("direcao.norte", salaB);
        salaB.adicionarSaida("direcao.sul", salaA);

        adicionarLocal(salaA);
        adicionarLocal(salaB);
        inicio = salaA;*/
    }

    private void inicializarMapa(String mapaString) throws FileNotFoundException {
        JsonReader reader = new JsonReader(new FileReader(basePath.resolve( "mapa/"+mapaString + ".json").toString()));
        JsonObject mapaJson = JsonParser.parseReader(reader).getAsJsonObject();
        JsonArray locaisJson = mapaJson.getAsJsonArray(salasKey);
        Gson gson = new Gson();
        for(JsonElement localJEl : locaisJson){
            JsonObject LocalJObj = localJEl.getAsJsonObject();
            switch (LocalJObj.get(tiposKey).getAsInt()){
                case 1 -> {
                    Sala sala = gson.fromJson(LocalJObj, Sala.class);
                    adicionarLocal(sala);
                }
            }
        }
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

    public void moverJogador(Jogador jogador, ILocal local){
        jogador.setLocalAtual(local);
    }

    public void adicionarLocal(@NonNull ILocal local){
        locaisMap.put(local.getCodigo(), local);
    }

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
