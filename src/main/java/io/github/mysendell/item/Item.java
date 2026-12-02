package io.github.mysendell.item;

import com.google.gson.*;
import com.google.gson.annotations.JsonAdapter;
import io.github.mysendell.Main;
import io.github.mysendell.alchemia.CatalisadorAlquemico;
import io.github.mysendell.alchemia.CompostoAlquemico;
import org.jspecify.annotations.Nullable;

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
    private CompostoAlquemico composto;
    private CatalisadorAlquemico catalisador;

    public Item(String nome, String descricao, double peso, String codigo, CompostoAlquemico composto, CatalisadorAlquemico catalisador) {
        this.nome = nome;
        this.descricao = descricao;
        this.peso = peso;
        this.codigo = codigo;
        this.composto = composto;
        this.catalisador = catalisador;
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
        if(catalisador != null)
            desc.append("\n!{catalisador}!: ").append(catalisador);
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

    public @Nullable CompostoAlquemico getComposto() {
        return composto;
    }

    public @Nullable CatalisadorAlquemico getCatalisador() {
        return catalisador;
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
            CatalisadorAlquemico catalisador = null;
            if(jsonObject.has("catalisador"))
                catalisador = context.deserialize(jsonObject.get("catalisador"), CatalisadorAlquemico.class);
            double peso = jsonObject.get("peso").getAsDouble();
            CompostoAlquemico compostoAlquemico = null;
            if(jsonObject.has("composto"))
                compostoAlquemico = gson.fromJson(jsonObject.get("composto"), CompostoAlquemico.class);
            return new Item(nome, descricao, peso, codigo, compostoAlquemico, catalisador);
        }
    }
}
