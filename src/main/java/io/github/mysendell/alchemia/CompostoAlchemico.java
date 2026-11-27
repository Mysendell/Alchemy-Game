package io.github.mysendell.alchemia;

import com.google.gson.*;
import com.google.gson.annotations.JsonAdapter;
import io.github.mysendell.Main;
import io.github.mysendell.interacao.ResultadoSimples;

import java.lang.reflect.Type;

@JsonAdapter(CompostoAlchemico.CompostoAlchemicoDeserializer.class)
public class CompostoAlchemico {
    private final int[] elementos;
    private String nome;

    public CompostoAlchemico(int[] elementos, String nome) {
        this.elementos = elementos;
        this.nome = nome;
    }

    public CompostoAlchemico(int[] elementos) {
        this.elementos = elementos;
    }

    public String getNome() {
        if(nome != null)
            return nome;

        CompostoAlchemico alvo = null;
        CompostoAlchemico[] compostos = Main.getAlchemiaControlador().getAllCompostos();
        for(CompostoAlchemico composto: compostos){
            if(alvo == null || composto.magnitude() > alvo.magnitude())
                alvo = composto;
        }

        if(alvo == null)
            return "!{composto.desconhecido}!";

        return (this.magnitude() / alvo.magnitude()) + "x !{" + alvo.getNome() + "}!";
    }

    public ResultadoSimples remover(int[] elementosSecundarios){
        int length = elementos.length;
        for(int i=0; i < length; i++){
            if(elementos[i] < elementosSecundarios[i] || elementos[i] * elementosSecundarios[i] < 0)
                return new ResultadoSimples("!{resultado.alchemia.insuficiente}!", false);
            elementos[i] -= elementosSecundarios[i];
        }
        return new ResultadoSimples("!{resultado.alchemia.removido}!", true);
    }

    public void adicionar(int[] elementosSecundarios){
        int length = elementos.length;
        for(int i=0; i < length; i++){
            elementos[i] += elementosSecundarios[i];
        }
    }

    public int[] semelhancas(int[] elementosSecundarios){
        int length = elementos.length;
        int[] semelhancas = new int[length];
        for(int i=0; i < length; i++){
            semelhancas[i] = Math.min(elementos[i], elementosSecundarios[i]);
        }
        return semelhancas;
    }

    public int magnitude(){
        int magnitude = 0;
        for(int particula : elementos)
            magnitude += Math.abs(particula);
        return magnitude;
    }

    public void clear(){
        int length = elementos.length;
        for(int i=0; i < length; i++){
            elementos[i] = 0;
        }
    }

    public int[] semelhancas(CompostoAlchemico compostoSecundario){
        int[] elementosSecundario = compostoSecundario.getElementos();
        return semelhancas(elementosSecundario);
    }

    public void adicionar(CompostoAlchemico compostoSecundario){
        int[] elementosSecundario = compostoSecundario.getElementos();
        adicionar(elementosSecundario);
    }

    public ResultadoSimples remover(CompostoAlchemico compostoSecundario){
        int[] elementosSecundario = compostoSecundario.getElementos();
        return remover(elementosSecundario);
    }

    public int[] getElementos(){
        return elementos;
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
