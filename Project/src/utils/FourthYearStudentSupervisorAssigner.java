package utils;

import users.GraduateStudent;
import research.Researcher;
import exceptions.InvalidSupervisorException;
import java.io.Serializable;

public class FourthYearStudentSupervisorAssigner implements Serializable {

    public void assignSupervisorToFourthYearStudent(GraduateStudent student, Researcher supervisor) 
            throws InvalidSupervisorException {
        
        if (supervisor == null) {
            throw new InvalidSupervisorException("Supervisor cannot be null");
        }
        
        if (student.getYear() < 4) {
            throw new InvalidSupervisorException("Supervisor can only be assigned to 4th year or graduate students");
        }

        student.setSupervisor(supervisor);
        Logger.getInstance().log("Supervisor " + supervisor + " assigned to student " + student.getFullName());
        System.out.println("Supervisor successfully assigned to " + student.getFullName());
    }
}