package com.example.bidyasagar.module2HomeWork.controllers;

import com.example.bidyasagar.module2HomeWork.dto.DepartmentDTO;
import com.example.bidyasagar.module2HomeWork.exception.ResourceNotFoundException;
import com.example.bidyasagar.module2HomeWork.services.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping(path = "/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<DepartmentDTO> getDepartmentByID(@PathVariable Long id) {
        Optional<DepartmentDTO> departmentDTO = departmentService.getDepartmentByID(id);

        return departmentDTO
                .map(departmentDTO1 -> ResponseEntity.ok(departmentDTO1))
                .orElseThrow(() -> new ResourceNotFoundException("Department Not found with id: "+id));
    }

    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments() {
        List<DepartmentDTO> departmentDTO = departmentService.getAllDepartments();

        return ResponseEntity.ok(departmentDTO);
    }
}
