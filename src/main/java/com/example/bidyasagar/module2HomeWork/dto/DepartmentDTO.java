package com.example.bidyasagar.module2HomeWork.dto;

import com.example.bidyasagar.module2HomeWork.annotations.PasswordValidation;
import com.example.bidyasagar.module2HomeWork.annotations.PrimeNumberValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {
    private String id;

    @NotBlank(message = "Department title can't be blank")
    private String title;

    @JsonProperty("isActive")
    private Boolean isActive;
    private LocalDate createdAt;

    @NotBlank(message = "Password cant be blank")
    @PasswordValidation
    private String password;

    // New Fields
    @Pattern(
            regexp = "^[A-Z]{2,5}-\\d{3,5}$",
            message = "Department code must be like HR-101 or SALES-1001"
    )
    private String departmentCode;       // @Pattern

    @Email(message = "Enter an valid email")
    @NotBlank(message = "Email can't be blank")
    private String email;                // @Email

    @URL(message = "Enter an valid website URL")
    private String website;              // @URL

    @Min(value = 1L, message = "Minimum 1 employees should be present")
    @Max(value = 100L,  message = "Maximum 100 employees should be present")
    private Integer maxEmployees;        // @Min, @Max

    @DecimalMax(value = "100000.99")
    @DecimalMin(value = "100.50")
    private Double budget;               // @DecimalMin, @DecimalMax

//    @PositiveOrZero
    @PrimeNumberValidation(message = "floorNumber should be Prime number")
    private Integer floorNumber;         // @PositiveOrZero

    @Size(min = 10, max = 300, message = "Description should be between 10 to 300 character")
    private String description;          // @Size, @Length

    @NotBlank(message = "cost center can't be blank")
    private String costCenter;           // @NotBlank

    @AssertFalse(message = "Remote is not allowed")
    private Boolean isRemoteAllowed;     // @AssertTrue / @AssertFalse

    @Future(message = "Planned closure date must be in future")
    private LocalDate plannedClosureDate; // @Future
}
