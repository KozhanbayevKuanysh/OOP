package exceptions;

import java.io.Serializable;

public class LowHIndexException extends Exception {
    private String message;

    public LowHIndexException(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public String getMessage() { return message; }
}
