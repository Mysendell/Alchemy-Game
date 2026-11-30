package io.github.mysendell.interacao;

import javafx.event.ActionEvent;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class TelaPrincipal extends Tela{ //todo fazer tela cheia
    private TextField entrada;
    private TextArea historico;
    private CompletableFuture<String> entradaFutura;

    public TelaPrincipal(){
        super(new VBox());
        VBox root = (VBox) super.getRoot();
        String css = getClass().getResource("/css/alquimia.css").toExternalForm();
        root.getStylesheets().add(css);
        root.getStyleClass().add("root");

        historico = new TextArea();
        entrada = new TextField();
        root.getChildren().add(historico);
        root.getChildren().add(entrada);

        entrada.getStyleClass().add("entrada");
        entrada.setPromptText("Digite aqui o seu comando");
        entrada.setOnAction((ActionEvent event) -> {
            if(entradaFutura != null) {
                entradaFutura.complete(entrada.getText());
                entrada.setText("");
            }
        });

        historico.setEditable(false);
        historico.setWrapText(true);
        VBox.setVgrow(historico, Priority.ALWAYS);
        historico.getStyleClass().add("historico");

        historico.requestFocus();
    }

    public void imprimirTexto(String texto) {
        historico.appendText("\n"+texto);
    }

    @Override
    public void limpar() {
        historico.clear();
    }

    public String lerEntrada() {
        entradaFutura = new CompletableFuture<>();
        try {
            return entradaFutura.get();
        } catch (InterruptedException e) { // todo treat
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
