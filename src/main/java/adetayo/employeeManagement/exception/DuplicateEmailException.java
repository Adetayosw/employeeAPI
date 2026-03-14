package adetayo.employeeManagement.exception;

public class DuplicateEmailException extends RuntimeException{


    public DuplicateEmailException(String email) {
        super("User already exists with email: " + email);
    }
}
