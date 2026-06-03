package com.example.bidyasagar.module2HomeWork.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {
    private String id;

    private String title;
    private Boolean isActive;
    private LocalDate createdAt;
}
