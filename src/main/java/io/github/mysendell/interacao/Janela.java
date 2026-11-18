package io.github.mysendell.interacao;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Janela extends Application implements ITerminal {
    private static Janela janela;

    private Janela() {}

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
        StackPane root = new StackPane();
        Scene scene = new Scene(root, 300, 250);
        principal.setScene(scene);
        principal.show();
    }

    public static void main(String args) {
        launch(args);
    }
}
