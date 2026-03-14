package adetayo.employeeManagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDateTime;

@Table(name = "employees")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    @Column(name="first_name", nullable = false, unique = true)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Column(name="last_name", nullable = false, unique = true)
    private String lastName;

    @Email(message="Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(name="email", nullable = false, unique = true)
    private String email;

    @NotNull(message="Salary is required")
    @Positive(message="Salary must be positive")
    @Column(name="salary", nullable = false)
    private Double salary;

    @NotBlank(message = "Department is required")
    @Column(name = "department", nullable = false)
    private String department;

    @NotBlank(message = "Job title is required")
    @Column(name = "job_title", nullable = false)
    private String jobTitle;


    @NotBlank(message = "Phone number is required")
    @Column(name="phone_number", nullable = false)
    private String phoneNumber;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }


}
