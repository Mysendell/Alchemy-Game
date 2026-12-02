package io.github.mysendell.alchemia;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import io.github.mysendell.ArquivoHelper;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AlquimiaControlador {
    private final ParticulaAlquemica[] particulas;
    private final Map<String, CatalisadorAlquemico> catalisadores;
    private final Map<String, CompostoAlquemico> compostos;

    private final String particulasKey = "particulas";
    private final String compostosKey = "compostos";
    private final String catalisadoresKey = "catalisadores";
    private TypeToken<ParticulaAlquemica[]> particulasType = new TypeToken<>() {};


    public AlquimiaControlador() throws IOException {
        this("alquemicaBase");
    }

    public AlquimiaControlador(String codigo) throws IOException {
        JsonReader jsonReader = ArquivoHelper.lerJson("/item/", codigo+".json");
        JsonObject jsonObject = JsonParser.parseReader(jsonReader).getAsJsonObject();
        Gson gson = new Gson();

        JsonArray particulasJson = jsonObject.getAsJsonArray(particulasKey);
        particulas = gson.fromJson(particulasJson, particulasType);

        JsonArray compostosJson = jsonObject.getAsJsonArray(compostosKey);
        int nCompostos = compostosJson.size();
        compostos = new HashMap<>(nCompostos);
        for(int i=0; i < nCompostos; i++){
            CompostoAlquemico compostoAlquemico = gson.fromJson(compostosJson.get(i), CompostoAlquemico.class);
            compostos.put(compostoAlquemico.getNome(), compostoAlquemico);
        }
        CompostoAlquemico vazio = compostos.values().stream().findFirst().get().clone();
        vazio.clear();
        compostos.put("composto.vazio", vazio);

        JsonArray catalisadoresJson = jsonObject.getAsJsonArray(catalisadoresKey);
        int nCatalisadores = catalisadoresJson.size();
        catalisadores = new HashMap<>(nCatalisadores);
        for(int i=0; i < nCatalisadores; i++){
            CatalisadorAlquemico catalisadorAlquemico = gson.fromJson(catalisadoresJson.get(i), CatalisadorAlquemico.class);
            catalisadores.put(catalisadorAlquemico.getNome(), catalisadorAlquemico);
        }
    }

    public @Nullable CompostoAlquemico getComposto(@Nullable String nome){
        return compostos.get(nome);
    }

    public @Nullable CatalisadorAlquemico getCatalisador(@Nullable String nome){
        return catalisadores.get(nome);
    }

    public @Nullable ParticulaAlquemica getParticula(@Nullable int numero){
        return particulas[numero];
    }

    public @NonNull CompostoAlquemico[] getAllCompostos(){
        return compostos.values().toArray(new CompostoAlquemico[0]);
    }
}
