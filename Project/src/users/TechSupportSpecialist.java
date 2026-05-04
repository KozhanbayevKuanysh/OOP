package users;

import enums.Language;
import enums.RequestStatus;
import models.Request;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TechSupportSpecialist extends Employee implements Serializable {

    private List<Request> assignedRequests = new ArrayList<>();

    public TechSupportSpecialist(String id, String firstName, String lastName, String email, 
                                String password, Language language) {
        super(id, firstName, lastName, email, password, language);
    }

    public List<Request> viewNewRequests() {
        System.out.println(getFullName() + " is viewing new requests.");
        return new ArrayList<>();
    }

    public void acceptRequest(Request request) {
        if (request != null) {
            request.setStatus(RequestStatus.ACCEPTED);
            assignedRequests.add(request);
            System.out.println("Request " + request.getRequestId() + " accepted.");
        }
    }

    public void rejectRequest(Request request) {
        if (request != null) {
            request.setStatus(RequestStatus.REJECTED);
            System.out.println("Request " + request.getRequestId() + " rejected.");
        }
    }

    public void markDone(Request request) {
        if (request != null) {
            request.setStatus(RequestStatus.DONE);
            System.out.println("Request " + request.getRequestId() + " marked as DONE.");
        }
    }

    public List<Request> getAssignedRequests() {
        return new ArrayList<>(assignedRequests);
    }

    @Override
    public String toString() {
        return super.toString() + " (Tech Support Specialist)";
    }
}