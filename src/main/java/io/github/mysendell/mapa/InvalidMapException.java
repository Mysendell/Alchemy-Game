package io.github.mysendell.mapa;

public class InvalidMapException extends RuntimeException {
    public InvalidMapException(String message) {
        super(message);
    }
    public InvalidMapException(Exception e){
        super(e);
    }
}
