package exceptionsdemo;

public class BusinessLogicError extends Error {

    public BusinessLogicError(String message) {
        super(message);
    }
}