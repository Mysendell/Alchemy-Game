package io.github.mysendell.alchemia;

import com.google.gson.*;
import com.google.gson.annotations.JsonAdapter;
import io.github.mysendell.Main;
import io.github.mysendell.interacao.ResultadoSimples;

import java.lang.reflect.Type;
import java.util.Arrays;

@JsonAdapter(CompostoAlquemico.CompostoAlquemicoDeserializer.class)
public class CompostoAlquemico {
    private int[] elementos;
    private String nome;

    public CompostoAlquemico(int[] elementos, String nome) {
        this.elementos = elementos;
        this.nome = nome;
    }

    public CompostoAlquemico(int[] elementos) {
        this.elementos = elementos;
    }

    public String getNome() {
        if(nome != null)
            return nome;

        CompostoAlquemico alvo = null;
        CompostoAlquemico[] compostos = Main.getAlquimiaControlador().getAllCompostos();
        for(CompostoAlquemico composto: compostos){
            if(this.contem(composto) && (alvo == null || composto.magnitude() > alvo.magnitude()))
                alvo = composto;
        }

        if(alvo == null)
            return "!{composto.desconhecido}!";

        return (this.magnitude() / alvo.magnitude()) + "x !{" + alvo.getNome() + "}!";
    }

    public ResultadoSimples remover(int[] elementosSecundarios){
        int length = elementos.length;
        int[] temporario = elementos.clone();
        for(int i=0; i < length; i++){
            if(temporario[i] < elementosSecundarios[i] || temporario[i] * elementosSecundarios[i] < 0)
                return new ResultadoSimples("!{resultado.alquimia.insuficiente}!", false);
            temporario[i] -= elementosSecundarios[i];
        }
        elementos = temporario;
        return new ResultadoSimples("!{resultado.alquimia.removido}!", true);
    }

    public boolean contem(int[] elementosSecundarios){
        int length = elementos.length;
        boolean resultado = true;
        for(int i=0; i < length; i++){
            if(elementos[i] < elementosSecundarios[i]){
                resultado = false;
                break;
            }
        }
        return resultado;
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

    public int[] semelhancas(CompostoAlquemico compostoSecundario){
        int[] elementosSecundario = compostoSecundario.getElementos();
        return semelhancas(elementosSecundario);
    }

    public boolean contem(CompostoAlquemico compostoSecundario){
        int[] elementosSecundario = compostoSecundario.getElementos();
        return contem(elementosSecundario);
    }

    public void adicionar(CompostoAlquemico compostoSecundario){
        int[] elementosSecundario = compostoSecundario.getElementos();
        adicionar(elementosSecundario);
    }

    public ResultadoSimples remover(CompostoAlquemico compostoSecundario){
        int[] elementosSecundario = compostoSecundario.getElementos();
        return remover(elementosSecundario);
    }

    public int[] getElementos(){
        return elementos;
    }

    public CompostoAlquemico clone(){
        return new CompostoAlquemico(elementos.clone(), nome);
    }

    @Override
    public String toString(){
        return Arrays.toString(elementos);
    }

    public static class CompostoAlquemicoDeserializer implements JsonDeserializer<CompostoAlquemico> {
        @Override
        public CompostoAlquemico deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            Gson gson = new Gson();
            if(json.isJsonArray()) {
                int[] particulas = gson.fromJson(json, int[].class);
                return new CompostoAlquemico(particulas);
            }
            if(json.isJsonPrimitive()){
                return Main.getAlquimiaControlador().getComposto(json.getAsString());
            }
            JsonObject jsonObject = json.getAsJsonObject();
            int[] particulas = gson.fromJson(jsonObject.get("elementos"), int[].class);
            String nome = jsonObject.get("nome").getAsString();
            return new CompostoAlquemico(particulas, nome);
        }
    }
}
