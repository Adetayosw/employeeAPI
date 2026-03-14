package adetayo.employeeManagement.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PartialUpdateEmployeeRequest {
    private String firstName;
    private String lastName;

    @Email(message = "Email must be valid")
    private String email;

    private String department;
    private String jobTitle;

    @Positive(message = "Salary must be positive")
    private Double salary;

    private String phoneNumber;
}
