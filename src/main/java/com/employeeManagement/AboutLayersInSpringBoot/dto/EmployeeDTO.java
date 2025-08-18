package com.employeeManagement.AboutLayersInSpringBoot.dto;

import com.employeeManagement.AboutLayersInSpringBoot.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import jakarta.validation.constraints.*;
import java.time.*;

// talks to presentation layer(controller) and service layer
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
    private Long id;

    @NotBlank(message = "Required field can't be null")
    @Size(min = 3, max = 10, message = "Range is 3 and 10 Characters")
    private String name;

    @Email(message = "Should be a Valid email")
    private String email;

    @Max(value = 80, message = "Age cannot be greater than 80")
    @Min(value = 18, message = "Age should be greater than 18")
    private Integer age;

    @NotBlank(message = "Role of emp can't be blank")
//    @Pattern(regexp = "^(ADMIN|USER)$")
    @EmployeeRoleValidation //custom annotation
    private String role; //this can be either ADMIN or USER

    @Positive(message = "salary can't be negative")
    private int salary;

    @PastOrPresent(message = "date can't be in future")
    private LocalDate dateOfJoining;

    @JsonProperty("isActive")
    private Boolean isActive;

}
