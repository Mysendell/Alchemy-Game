package io.github.mysendell.interacao;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;

public class Janela extends Application implements ITerminal {
    private TelaPrincipal telaPrincipal;
    private TelaInicial telaInicial;
    private Tela telaAtual;
    private Stage principal;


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
        Platform.runLater(() -> telaAtual.imprimirTexto(texto));
    }

    @Override
    public String lerEntrada() {
        return telaPrincipal.lerEntrada();
    }

    @Override
    public void start(Stage principal) {
        this.principal = principal;
        principal.setOnCloseRequest(we -> System.exit(0));
        principal.setTitle("Instituto de Alquimia");
        telaPrincipal = new TelaPrincipal();
        telaInicial = new TelaInicial();
        principal.setMaximized(true);
        telaAtual = telaInicial;
        principal.setScene(telaAtual);
        principal.show();
    }

    public void iniciarJogo(){
        telaAtual = telaPrincipal;
        principal.setScene(telaAtual);
    }
}
