package io.github.mysendell.interacao;

import javafx.scene.Parent;
import javafx.scene.Scene;

public abstract class Tela extends Scene{
    public Tela(Parent root) {
        super(root);
    }
    public abstract void imprimirTexto(String texto);
    public abstract void limpar();
}
