package io.github.mysendell.mapa;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import io.github.mysendell.Main;
import io.github.mysendell.alchemia.CompostoAlquemico;
import io.github.mysendell.interacao.Resultado;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Item;
import org.jspecify.annotations.NonNull;

import java.lang.reflect.Type;

@JsonAdapter(PortaSimples.PortaSimplesDeserializer.class)

public class PortaSimples implements ILocal{
    private String descricao, chave;
    private Sala saida1, saida2;
    private String saida1Direcao, saida2Direcao;
    private boolean aberta;
    private final String codigo;
    private CompostoAlquemico composto;
    private CompostoAlquemico[] necessarios;

    public PortaSimples(String descricao, String chave, boolean aberta, String codigo, CompostoAlquemico composto, CompostoAlquemico[] necessarios) {
        this.descricao = descricao;
        this.chave = chave;
        this.aberta = aberta;
        this.codigo = codigo;
        this.composto = composto;
        this.necessarios = necessarios;
    }

    @Override
    public Resultado<Sala> acharSaida(@NonNull String direcao) {
        if(!aberta){
            return new Resultado<>("!{salas.porta.fechada}!", false, null);
        }
        else if(direcao.equals(saida1Direcao))
            return new Resultado<>("", true, saida1);
        else if(direcao.equals(saida2Direcao))
            return new Resultado<>("", true, saida2);
        return null;
    }

    @Override
    public String descricaoCompleta() {
        return descricao;
    }

    @Override
    public ResultadoSimples usarItem(@NonNull Item item) {
        if(aberta)
            return new ResultadoSimples("!{salas.porta.aberta}!", true);

        if(item.getCodigo().equals(chave) && !aberta){
            aberta = true;
            return new ResultadoSimples("!{salas.porta.aberta}!", true);
        }
        if(item.getComposto() != null) {
            int[] temporario = composto.getElementos().clone();
            composto.adicionar(item.getComposto());
            for (CompostoAlquemico compostoNecessario : necessarios) {
                if (!composto.contem(compostoNecessario)) {
                    aberta = true;
                    return new ResultadoSimples("!{salas.porta.destruida}!", true);
                }
            }

            composto.clear();
            composto.adicionar(temporario);
        }
        return new ResultadoSimples("!{salas.porta.chaveErrada}!", false);
    }

    @Override
    public boolean estaAberta() {
        return aberta;
    }

    public void setAberta(boolean aberta){
        this.aberta = aberta;
    }

    public void mudarAberta(){
        aberta = !aberta;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    /**
     * Define as salas nos dois lados da porta.
     * @param saida1Direcao a direção da saída em relação à segunda sala.
     * @param saida1 a primeira sala.
     * @param saida2Direcao a direção da saída em relação à primeira sala.
     * @param saida2 a segunda sala.
     */

    public void setTransicoes(String saida1Direcao, Sala saida1, String saida2Direcao, Sala saida2){
        this.saida1Direcao = saida1Direcao;
        this.saida1 = saida1;
        this.saida2Direcao = saida2Direcao;
        this.saida2 = saida2;
    }

    public static class PortaSimplesDeserializer implements JsonDeserializer<PortaSimples> {
        @Override
        public PortaSimples deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
            if(json.isJsonPrimitive()){
                return (PortaSimples) Main.getMapa().getLocal(json.getAsString());
            }
            JsonObject jsonObject = json.getAsJsonObject();
            String codigo = jsonObject.get("codigo").getAsString();
            String descricao = jsonObject.get("descricao").getAsString();
            boolean aberto = jsonObject.get("aberta").getAsBoolean();
            String chave = "";
            if(jsonObject.has("chave"))
                chave = jsonObject.get("chave").getAsString();
            CompostoAlquemico composto = Main.getAlquimiaControlador().getComposto("composto.vazio");
            if(jsonObject.has("composto"))
                composto = context.deserialize(jsonObject.get("composto"), CompostoAlquemico.class);
            CompostoAlquemico[] necessarios = null;
            if(jsonObject.has("necessarios"))
                necessarios = context.deserialize(jsonObject.get("necessarios"), CompostoAlquemico[].class);
            return new PortaSimples(descricao, chave, aberto, codigo, composto, necessarios);
        }
    }
}
