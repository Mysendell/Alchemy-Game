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

public class AlchemiaControlador {
    private final ParticulaAlchemica[] particulas;
    private final Map<String, CatalizadorAlchemico> catalizadores;
    private final Map<String, CompostoAlchemico> compostos;

    private final String particulasKey = "particulas";
    private final String compostosKey = "compostos";
    private final String catalizadoresKey = "catalizadores";
    private TypeToken<ParticulaAlchemica[]> particulasType = new TypeToken<>() {};


    public AlchemiaControlador() throws IOException {
        this("alchemicaBase");
    }

    public AlchemiaControlador(String codigo) throws IOException {
        JsonReader jsonReader = ArquivoHelper.lerJson("/item/", codigo+".json");
        JsonObject jsonObject = JsonParser.parseReader(jsonReader).getAsJsonObject();
        Gson gson = new Gson();

        JsonArray particulasJson = jsonObject.getAsJsonArray(particulasKey);
        particulas = gson.fromJson(particulasJson, particulasType);

        JsonArray compostosJson = jsonObject.getAsJsonArray(compostosKey);
        int nCompostos = compostosJson.size();
        compostos = new HashMap<>(nCompostos);
        for(int i=0; i < nCompostos; i++){
            CompostoAlchemico compostoAlchemico = gson.fromJson(compostosJson.get(i), CompostoAlchemico.class);
            compostos.put(compostoAlchemico.getNome(), compostoAlchemico);
        }
        CompostoAlchemico vazio = compostos.values().stream().findFirst().get().clone();
        vazio.clear();
        compostos.put("composto.vazio", vazio);

        JsonArray catalizadoresJson = jsonObject.getAsJsonArray(catalizadoresKey);
        int nCatalizadores = catalizadoresJson.size();
        catalizadores = new HashMap<>(nCatalizadores);
        for(int i=0; i < nCatalizadores; i++){
            CatalizadorAlchemico catalizadorAlchemico = gson.fromJson(catalizadoresJson.get(i), CatalizadorAlchemico.class);
            catalizadores.put(catalizadorAlchemico.getNome(), catalizadorAlchemico);
        }
    }

    public @Nullable CompostoAlchemico getComposto(@Nullable String nome){
        return compostos.get(nome);
    }

    public @Nullable CatalizadorAlchemico getCatalizador(@Nullable String nome){
        return catalizadores.get(nome);
    }

    public @Nullable ParticulaAlchemica getParticula(@Nullable int numero){
        return particulas[numero];
    }

    public @NonNull CompostoAlchemico[] getAllCompostos(){
        return compostos.values().toArray(new CompostoAlchemico[0]);
    }
}
