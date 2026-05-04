package exceptions;

import java.io.Serializable;

public class NonResearcherJoinException extends Exception {
    private String message;

    public NonResearcherJoinException(String message) {
        super(message);
        this.message = message;
    }

    @Override
    public String getMessage() { return message; }
}