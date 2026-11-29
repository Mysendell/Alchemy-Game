package io.github.mysendell.item;

import com.google.gson.*;
import com.google.gson.annotations.JsonAdapter;
import io.github.mysendell.Main;
import io.github.mysendell.alchemia.CatalizadorAlchemico;
import io.github.mysendell.alchemia.CompostoAlchemico;

import java.lang.reflect.Type;

/**
 * Representa um item
 */
@JsonAdapter(Item.ItemDeserializer.class)
public class Item {
    private String nome;
    private String descricao;
    private double peso;
    private String codigo;
    private CompostoAlchemico composto;
    private CatalizadorAlchemico catalizador;

    public Item(String nome, String descricao, double peso, String codigo, CompostoAlchemico composto, CatalizadorAlchemico catalizador) {
        this.nome = nome;
        this.descricao = descricao;
        this.peso = peso;
        this.codigo = codigo;
        this.composto = composto;
        this.catalizador = catalizador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String descricao(){
        return "[!{"+codigo+"}!] !{"+nome+"}! | !{"+descricao+"}! ("+peso+"!{misc.kilos}!)";
    }

    public String descricaoCompleta(){
        StringBuilder desc = new StringBuilder(descricao());
        if(composto != null)
            desc.append("\n!{composto}!: ").append(composto);
        if(catalizador != null)
            desc.append("\n!{catalizador}!: ").append(catalizador);
        return desc.toString();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public CompostoAlchemico getComposto() {
        return composto;
    }

    public CatalizadorAlchemico getCatalizador() {
        return catalizador;
    }

    public static class ItemDeserializer implements JsonDeserializer<Item> {
        @Override
        public Item deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            Gson gson = new Gson();
            if(json.isJsonPrimitive()){
                return Main.getItemControlador().getItem(json.getAsString());
            }
            JsonObject jsonObject = json.getAsJsonObject();
            String codigo = jsonObject.get("codigo").getAsString();
            String nome = jsonObject.get("nome").getAsString();
            String descricao = jsonObject.get("descricao").getAsString();
            CatalizadorAlchemico catalizador = null;
            if(jsonObject.has("catalizador"))
                catalizador = context.deserialize(jsonObject.get("catalizador"), CatalizadorAlchemico.class);
            double peso = jsonObject.get("peso").getAsDouble();
            CompostoAlchemico compostoAlchemico = null;
            if(jsonObject.has("composto"))
                compostoAlchemico = gson.fromJson(jsonObject.get("composto"), CompostoAlchemico.class);
            return new Item(nome, descricao, peso, codigo, compostoAlchemico, catalizador);
        }
    }
}
