package exceptionsdemo;

public class InvalidProjectFileException extends Exception {

    public InvalidProjectFileException(String message) {
        super(message);
    }
}