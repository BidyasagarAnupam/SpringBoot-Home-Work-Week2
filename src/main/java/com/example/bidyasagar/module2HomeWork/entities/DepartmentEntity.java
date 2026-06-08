package com.example.bidyasagar.module2HomeWork.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "department")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    @JsonProperty("isActive")
    private Boolean isActive;
    private LocalDate createdAt;
    private String password;

    // New Fields
    private String departmentCode;       // @Pattern
    private String email;                // @Email
    private String website;              // @URL
    private Integer maxEmployees;        // @Min, @Max
    private Double budget;               // @DecimalMin, @DecimalMax
    private Integer floorNumber;         // @PositiveOrZero
    private String description;          // @Size, @Length
    private String costCenter;           // @NotBlank
    private Boolean isRemoteAllowed;     // @AssertTrue / @AssertFalse
    private LocalDate plannedClosureDate; // @Future
}
