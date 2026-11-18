package io.github.mysendell.interacao;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Janela extends Application implements ITerminal {
    private static Janela janela;

    public static Janela getInstance(){
        if(janela == null)
            janela = new Janela();
        return janela;
    }

    @Override
    public void imprimirTexto(String texto) {

    }

    @Override
    public String lerEntrada() {
        return "";
    }

    @Override
    public void start(Stage principal) throws Exception {
        principal.setTitle("Instituto de Alquimia");
        TilePane root = new TilePane();
        Scene scene = new Scene(root, 300, 250);

        Label l = new Label("button not selected");

        // action event
        EventHandler<ActionEvent> event = e -> l.setText("   button   selected    ");
        Button button = new Button();
        root.getChildren().add(button);
        root.getChildren().add(l);
        button.setOnAction(event);

        principal.setScene(scene);
        principal.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
