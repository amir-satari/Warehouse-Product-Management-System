package ir.maktabsharif.exception;

public class DatabaseOperationException extends RuntimeException {
    public DatabaseOperationException(String message,Throwable Cause) {
        super(message,Cause);
    }
}
