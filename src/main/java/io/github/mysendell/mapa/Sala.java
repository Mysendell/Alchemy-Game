package io.github.mysendell.mapa;

import io.github.mysendell.interacao.Resultado;
import io.github.mysendell.interacao.ResultadoSimples;
import io.github.mysendell.item.Inventario;
import io.github.mysendell.item.Item;
import io.github.mysendell.mapa.objeto.Objeto;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/**
 * Representa uma sala no jogo, salas estão sempre abertas e possuem um inventário
 * @see io.github.mysendell.mapa.ILocal
 */
public class Sala implements ILocal {
    private String nome, descricao;
    private final String codigo;
    private final Map<String, ILocal> saidas;
    private final Map<String, Objeto> objetosMap;
    private final Inventario inventario;

    public Sala(@NonNull String nome, @NonNull String descricao, String codigo) {
        this.nome = nome;
        this.descricao = descricao;
        this.codigo = codigo;
        saidas = new HashMap<>();
        objetosMap = new HashMap<>();
        inventario = new Inventario();
    }

    // Construtor sem parâmetros para uso com reflexão
    public Sala(){
        codigo = null;
        saidas = new HashMap<>();
        objetosMap = new HashMap<>();
        inventario = new Inventario();
    }

    /**
     * Adiciona um {@code ILocal} associado a uma saída específica à sala.
     * @param direcao direção em que a saída será adicionada.
     * @param sala a sala ou porta que será adicionada à saída.
     */

    public void adicionarSaida(@NonNull String direcao, @Nullable ILocal sala){
        saidas.put(direcao, sala);
    }

    /**
     * Adiciona um {@code Objeto} à sala.
     * @param codigo código que deverá ser usado pelo jogador para se referir ao objeto.
     * @param objeto o objeto a ser adicionado.
     */

    public void adicionarObjeto(@NonNull String codigo, @Nullable Objeto objeto){
        objetosMap.put(codigo, objeto);
    }

    /**
     * Cria uma descrição textual da sala no seu estado atual.
     * @return uma {@code String} contendo nome, descrição estática base, itens, objetos e saídas da sala, nessa ordem.
     */

    public String descricaoCompleta(){
        StringBuilder descricaoCompleta = new StringBuilder("##!{" + nome + "}!##\n" + "!{" + descricao + "}!");
        if(inventario.tamanho() > 1)
            descricaoCompleta.append("\n!{salas.itens}!\n").append(inventario);
        else if (inventario.tamanho() == 1)
            descricaoCompleta.append("\n!{salas.item}!\n").append(inventario);
        if(!objetosMap.isEmpty()){
            if(objetosMap.size() == 1)
                descricaoCompleta.append("\n!{salas.desc.objeto}!\n");
            else
                descricaoCompleta.append("\n!{salas.desc.objetos}!\n");
            for(Objeto objeto : objetosMap.values()){
                descricaoCompleta.append("!{").append(objeto.getCodigo()).append("}! | ");
            }
            descricaoCompleta.deleteCharAt(descricaoCompleta.length()-2);
        }
        if(saidas.isEmpty()) descricaoCompleta.append("\n!{salas.semSaida}!");
        else {
            if(saidas.size() > 1) descricaoCompleta.append("\n!{salas.saidas}!\n");
            else descricaoCompleta.append("\n!{salas.saida}!\n");
            for(String chave: saidas.keySet()) {
                descricaoCompleta.append("!{").append(chave).append("}! "); //todo tratar
            }
            descricaoCompleta = new StringBuilder(descricaoCompleta.substring(0, descricaoCompleta.length() - 1));
        }
        descricaoCompleta.append("\n");
        return descricaoCompleta.toString();
    }

    @Override
    public ResultadoSimples usarItem(@NonNull Item item) {
        return new ResultadoSimples("!{salas.porta.semUso}!", false);
    }

    /**
     * Procura a sala associada a dada direção entre as saídas.
     * @param direcao a direção que se deseja saber a saída.
     * @return um {@code Resultado<Sala>} contendo a sala correspondente à saída, caso exista, ou contendo esta sala, caso contrário.
     */

    public Resultado<Sala> acharSaida(@NonNull String direcao){
        ILocal local = saidas.get(direcao);
        if(local instanceof Sala sala)
            return new Resultado<>("", true, sala);
        else if(local == null)
            return new Resultado<>("", false, this);
        else
            return local.acharSaida(direcao);
    }

    @Override
    public boolean estaAberta(){
        return true;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public Map<String, ILocal> getSaidas() {
        return saidas;
    }

    public Inventario getInventario() {
        return inventario;
    }

    public void setNome(@NonNull String nome) {
        this.nome = nome;
    }

    public void setDescricao(@NonNull String descricao) {
        this.descricao = descricao;
    }

    public @Nullable ILocal getSaida(@Nullable String direcao){
        return saidas.get(direcao);
    }

    public @Nullable Objeto getObjeto(@Nullable String codigo){
        return objetosMap.get(codigo);
    }
}
