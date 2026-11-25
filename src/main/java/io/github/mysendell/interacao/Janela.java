package io.github.mysendell.interacao;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;

public class Janela extends Application implements ITerminal {
    private TextField entrada;
    private TextArea historico;
    private VBox root;
    private Scene scene;
    private Stage principal;
    private CompletableFuture<String> entradaFutura;

    public Janela() throws InterruptedException {
        CountDownLatch startupLatch = new CountDownLatch(1);

        Platform.startup(() -> {
            try {
                start(new Stage());
            } catch (Exception e) {
                throw new RuntimeException(e);
            } finally {
                startupLatch.countDown();
            }
        });

        startupLatch.await();
    }

    @Override
    public void imprimirTexto(String texto) {
        historico.appendText("\n"+texto);
    }

    @Override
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

    @Override
    public void start(Stage principal) {
        this.principal = principal;
        principal.setOnCloseRequest(we -> System.exit(0));
        principal.setTitle("Instituto de Alquimia");
        root = new VBox();
        scene = new Scene(root, 250, 300);
        String css = getClass().getResource("/css/alchemia.css").toExternalForm();
        scene.getStylesheets().add(css);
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
        principal.setScene(scene);
        principal.show();
    }
}
