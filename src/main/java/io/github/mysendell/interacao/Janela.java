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

import java.util.concurrent.CountDownLatch;

public class Janela extends Application implements ITerminal {

    public Janela() throws InterruptedException {
        CountDownLatch startupLatch = new CountDownLatch(1);

        Platform.startup(() -> {
            try {
                start(new Stage());
                Platform.setImplicitExit(true);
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

    }

    @Override
    public String lerEntrada() {
        return "";
    }

    @Override
    public void start(Stage principal) {
        principal.setTitle("Instituto de Alquimia");
        VBox root = new VBox();
        Scene scene = new Scene(root, 250, 300);
        String css = getClass().getResource("/css/alchemia.css").toExternalForm();
        scene.getStylesheets().add(css);
        root.getStyleClass().add("root");

        TextArea historico = new TextArea("button not selected");
        TextField entrada = new TextField();
        root.getChildren().add(historico);
        root.getChildren().add(entrada);

        entrada.getStyleClass().add("entrada");
        entrada.setPromptText("Digite aqui o seu comando");

        historico.setEditable(false);
        historico.setWrapText(true);
        VBox.setVgrow(historico, Priority.ALWAYS);
        historico.getStyleClass().add("historico");

        historico.requestFocus();
        principal.setScene(scene);
        principal.show();
    }
}
