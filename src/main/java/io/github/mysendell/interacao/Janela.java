package io.github.mysendell.interacao;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;

import java.util.concurrent.CountDownLatch;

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
        principal.setFullScreen(true);
        telaAtual = telaInicial;
        principal.setScene(telaAtual);
        principal.show();
    }

    private void trocarTela(Tela tela){
        Platform.runLater(() -> {
            boolean full = principal.isFullScreen();
            telaAtual = tela;
            telaAtual.limpar();
            principal.setScene(telaAtual);
            if(principal.isFullScreen() != full)
                principal.setFullScreen(full);
        });
    }

    public void iniciarJogo(){
        trocarTela(telaPrincipal);
    }

    public void reiniciar(){
        trocarTela(telaInicial);
    }

    public void limpar(){
        Platform.runLater(() -> {
            telaAtual.limpar();
        });
    }

    @Override
    public void fechar() {
        Platform.exit();
    }

}
