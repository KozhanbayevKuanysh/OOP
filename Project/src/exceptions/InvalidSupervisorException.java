package exceptions;

import java.io.Serializable;

public class InvalidSupervisorException extends Exception {
    private String message;

    public InvalidSupervisorException(String message) {
        super(message);
        this.message = message;
    }
}