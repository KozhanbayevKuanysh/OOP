package models;

import enums.RequestStatus;
import users.Employee;
import users.TechSupportSpecialist;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

public class Request implements Serializable {

    private String requestId;
    private Employee requester;
    private String description;
    private RequestStatus status;
    private String timestamp;
    private TechSupportSpecialist resolvedBy;

    public Request(Employee requester, String description) {
        this.requestId = "REQ" + System.currentTimeMillis();
        this.requester = requester;
        this.description = description;
        this.status = RequestStatus.NEW;
        this.timestamp = LocalDateTime.now().toString();
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public void setResolvedBy(TechSupportSpecialist resolvedBy) {
        this.resolvedBy = resolvedBy;
    }

    public String getRequestId() {
        return requestId;
    }

    public Employee getRequester() {
        return requester;
    }

    public String getDescription() {
        return description;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public TechSupportSpecialist getResolvedBy() {
        return resolvedBy;
    }

    public boolean isFinal() {
        return status == RequestStatus.REJECTED || status == RequestStatus.DONE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Request)) return false;
        Request request = (Request) o;
        return Objects.equals(requestId, request.requestId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(requestId);
    }

    @Override
    public String toString() {
        return "Request[" + requestId + "] | " + status + " | " + description;
    }
}