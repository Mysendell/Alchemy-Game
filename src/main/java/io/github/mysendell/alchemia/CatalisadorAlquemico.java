package io.github.mysendell.alchemia;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import io.github.mysendell.Main;

import java.lang.reflect.Type;

@JsonAdapter(CatalisadorAlquemico.CatalisadorAlquemicoDeserializer.class)

public class CatalisadorAlquemico {
    private String nome;
    private CompostoAlquemico separa, junta, cria, remove;

    public CatalisadorAlquemico(String nome, CompostoAlquemico separa, CompostoAlquemico junta, CompostoAlquemico cria, CompostoAlquemico remove) {
        this.nome = nome;
        this.separa = separa;
        this.junta = junta;
        this.cria = cria;
        this.remove = remove;
    }


    public String getNome() {
        return nome;
    }

    public CompostoAlquemico getSepara() {
        return separa;
    }

    public CompostoAlquemico getJunta() {
        return junta;
    }

    public CompostoAlquemico getCria() {
        return cria;
    }

    public CompostoAlquemico getRemove() {
        return remove;
    }

    @Override
    public String toString(){
        StringBuilder desc = new StringBuilder();
        if(separa != null)
            desc.append("\n\t!{catalisador.separa}!: ").append(separa);
        if(junta != null)
            desc.append("\n\t!{catalisador.junta}!: ").append(junta);
        if(cria != null)
            desc.append("\n\t!{catalisador.cria}!: ").append(cria);
        if(remove != null)
            desc.append("\n\t!{catalisador.remove}!: ").append(remove);
        return desc.toString();
    }

    public static class CatalisadorAlquemicoDeserializer implements JsonDeserializer<CatalisadorAlquemico> {
        @Override
        public CatalisadorAlquemico deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            if(json.isJsonPrimitive()){
                return Main.getAlquimiaControlador().getCatalisador(json.getAsString());
            }
            JsonObject jsonObject = json.getAsJsonObject();
            CompostoAlquemico cria = null;
            if(jsonObject.has("cria"))
                cria = context.deserialize(jsonObject.get("cria"), CompostoAlquemico.class);

            CompostoAlquemico remove = null;
            if(jsonObject.has("remove"))
                remove = context.deserialize(jsonObject.get("remove"), CompostoAlquemico.class);

            CompostoAlquemico junta = null;
            if(jsonObject.has("junta"))
                junta = context.deserialize(jsonObject.get("junta"), CompostoAlquemico.class);

            CompostoAlquemico separa = null;
            if(jsonObject.has("separa"))
                separa = context.deserialize(jsonObject.get("separa"), CompostoAlquemico.class);

            String nome =jsonObject.get("nome").getAsString();
            return new CatalisadorAlquemico(nome, separa, junta, cria, remove);
        }
    }
}
