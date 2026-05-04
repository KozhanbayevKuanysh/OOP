package enums;

public enum RequestStatus {
    NEW,
    VIEWED,
    ACCEPTED,
    REJECTED,
    DONE;

    public boolean isFinal() {
        return this == REJECTED || this == DONE;
    }
}
