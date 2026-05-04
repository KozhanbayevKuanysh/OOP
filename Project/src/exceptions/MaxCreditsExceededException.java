package exceptions;

import java.io.Serializable;

public class MaxCreditsExceededException extends Exception implements Serializable {
    private final int currentCredits;
    private final int maxCredits = 21;
    private String message;
    
    public MaxCreditsExceededException(String message, int current) {
        super(String.format("Cannot register: maximum 21 credits exceeded. Current: %d", current));
        this.message = message;
        this.currentCredits = current;
    }

    public int getCurrentCredits() {
        return currentCredits;
    }
}