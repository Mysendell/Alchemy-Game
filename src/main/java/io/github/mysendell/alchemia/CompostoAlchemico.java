package io.github.mysendell.alchemia;

import com.google.gson.*;
import com.google.gson.annotations.JsonAdapter;
import io.github.mysendell.Main;

import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@JsonAdapter(CompostoAlchemico.CompostoAlchemicoDeserializer.class)
public class CompostoAlchemico {
    private int[] elementos;
    private String nome;

    public CompostoAlchemico(int[] elementos, String nome) {
        this.elementos = elementos;
        this.nome = nome;
    }

    public CompostoAlchemico(int[] elementos) {
        this.elementos = elementos;
    }

    public String getNome() {
        return nome;
    }

    public static class CompostoAlchemicoDeserializer implements JsonDeserializer<CompostoAlchemico> {
        @Override
        public CompostoAlchemico deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            Gson gson = new Gson();
            if(json.isJsonArray()) {
                int[] particulas = gson.fromJson(json, int[].class);
                return new CompostoAlchemico(particulas);
            }
            if(json.isJsonPrimitive()){
                return Main.getAlchemiaControlador().getComposto(json.getAsString());
            }
            JsonObject jsonObject = json.getAsJsonObject();
            int[] particulas = gson.fromJson(jsonObject.get("elementos"), int[].class);
            String nome = jsonObject.get("nome").getAsString();
            return new CompostoAlchemico(particulas, nome);
        }
    }
}
