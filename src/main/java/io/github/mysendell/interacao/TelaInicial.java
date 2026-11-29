package io.github.mysendell.interacao;

import io.github.mysendell.Main;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class TelaInicial extends Tela {
    Label mensagemErro;

    public TelaInicial() {
        super(new ScrollPane());
        String css = getClass().getResource("/css/alchemia.css").toExternalForm();
        ScrollPane scrollPane = (ScrollPane) super.getRoot();
        scrollPane.getStylesheets().add(css);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.getStyleClass().add("edge-to-edge");
        scrollPane.getStyleClass().add("hitorico");

        VBox root = new VBox();
        //root.getStylesheets().add(css);
        root.getStyleClass().add("root");
        VBox configuracoes = new VBox();
        configuracoes.getStyleClass().add("root");
        configuracoes.setId("configuracoes");

        TextField linguagem = new TextField("pt_br");
        Label linguagemLabel = new Label("Linguagem:");
        linguagemLabel.setLabelFor(linguagem);
        linguagem.getStyleClass().add("entrada");
        linguagemLabel.getStyleClass().add("label");

        TextField mapa = new TextField("mapaBase");
        Label mapaLabel = new Label("Mapa:");
        mapaLabel.setLabelFor(mapa);
        mapa.getStyleClass().add("entrada");
        mapaLabel.getStyleClass().add("label");

        TextField itens = new TextField("itensBase");
        Label itensLabel = new Label("Itens:");
        itensLabel.setLabelFor(itens);
        itens.getStyleClass().add("entrada");
        itensLabel.getStyleClass().add("label");

        TextField objetos = new TextField("objetosBase");
        Label objetosLabel = new Label("Objetos:");
        objetosLabel.setLabelFor(objetos);
        objetos.getStyleClass().add("entrada");
        objetosLabel.getStyleClass().add("label");

        TextField alchemia = new TextField("alchemiaBase");
        Label alchemiaLabel = new Label("Alchemia:");
        alchemiaLabel.setLabelFor(alchemia);
        alchemia.getStyleClass().add("entrada");
        alchemiaLabel.getStyleClass().add("label");

        Button botaoJogar = new Button("JOGAR");
        botaoJogar.setOnAction((ActionEvent event) -> {
            Main.iniciarContexto(linguagem.getText(), mapa.getText(),
                    itens.getText(), objetos.getText(), alchemia.getText());
        });

        mensagemErro = new Label();
        mensagemErro.getStyleClass().add("label");

        scrollPane.setContent(root);
        root.getChildren().add(botaoJogar);
        root.getChildren().add(configuracoes);
        root.getChildren().add(mensagemErro);
        configuracoes.getChildren().add(linguagemLabel);
        configuracoes.getChildren().add(linguagem);
        configuracoes.getChildren().add(mapaLabel);
        configuracoes.getChildren().add(mapa);
        configuracoes.getChildren().add(itensLabel);
        configuracoes.getChildren().add(itens);
        configuracoes.getChildren().add(objetosLabel);
        configuracoes.getChildren().add(objetos);
        configuracoes.getChildren().add(alchemiaLabel);
        configuracoes.getChildren().add(alchemia);
    }

    @Override
    public void imprimirTexto(String texto) {
        mensagemErro.setText(texto);
    }

    @Override
    public void limpar() {
        mensagemErro.setText("");
    }
}
