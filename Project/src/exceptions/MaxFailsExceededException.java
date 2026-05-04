package exceptions;

import java.io.Serializable;

public class MaxFailsExceededException extends Exception implements Serializable {
    private final int failCount;

    public MaxFailsExceededException(int failCount) {
        super(String.format("Student has exceeded maximum allowed fails. Fails: %d (max 3)", failCount));
        this.failCount = failCount;
    }

    public int getFailCount() {
        return failCount;
    }
}