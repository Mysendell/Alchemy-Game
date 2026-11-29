package io.github.mysendell.alchemia;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import io.github.mysendell.Main;

import java.lang.reflect.Type;

@JsonAdapter(CatalizadorAlchemico.CatalizadorAlchemicoDeserializer.class)

public class CatalizadorAlchemico {
    private String nome;
    private CompostoAlchemico separa, junta, cria, remove;

    public CatalizadorAlchemico(String nome, CompostoAlchemico separa, CompostoAlchemico junta, CompostoAlchemico cria, CompostoAlchemico remove) {
        this.nome = nome;
        this.separa = separa;
        this.junta = junta;
        this.cria = cria;
        this.remove = remove;
    }


    public String getNome() {
        return nome;
    }

    public CompostoAlchemico getSepara() {
        return separa;
    }

    public CompostoAlchemico getJunta() {
        return junta;
    }

    public CompostoAlchemico getCria() {
        return cria;
    }

    public CompostoAlchemico getRemove() {
        return remove;
    }

    @Override
    public String toString(){
        StringBuilder desc = new StringBuilder();
        if(separa != null)
            desc.append("\n\t!{catalizador.separa}!: ").append(separa);
        if(junta != null)
            desc.append("\n\t!{catalizador.junta}!: ").append(junta);
        if(cria != null)
            desc.append("\n\t!{catalizador.cria}!: ").append(cria);
        if(remove != null)
            desc.append("\n\t!{catalizador.remove}!: ").append(remove);
        return desc.toString();
    }

    public static class CatalizadorAlchemicoDeserializer implements JsonDeserializer<CatalizadorAlchemico> {
        @Override
        public CatalizadorAlchemico deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            if(json.isJsonPrimitive()){
                return Main.getAlchemiaControlador().getCatalizador(json.getAsString());
            }
            JsonObject jsonObject = json.getAsJsonObject();
            CompostoAlchemico cria = null;
            if(jsonObject.has("cria"))
                cria = context.deserialize(jsonObject.get("cria"), CompostoAlchemico.class);

            CompostoAlchemico remove = null;
            if(jsonObject.has("remove"))
                remove = context.deserialize(jsonObject.get("remove"), CompostoAlchemico.class);

            CompostoAlchemico junta = null;
            if(jsonObject.has("junta"))
                junta = context.deserialize(jsonObject.get("junta"), CompostoAlchemico.class);

            CompostoAlchemico separa = null;
            if(jsonObject.has("separa"))
                separa = context.deserialize(jsonObject.get("separa"), CompostoAlchemico.class);

            String nome =jsonObject.get("nome").getAsString();
            return new CatalizadorAlchemico(nome, separa, junta, cria, remove);
        }
    }
}
