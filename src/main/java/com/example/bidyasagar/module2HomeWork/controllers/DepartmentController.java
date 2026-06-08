package com.example.bidyasagar.module2HomeWork.controllers;

import com.example.bidyasagar.module2HomeWork.dto.DepartmentDTO;
import com.example.bidyasagar.module2HomeWork.exception.ResourceNotFoundException;
import com.example.bidyasagar.module2HomeWork.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public ResponseEntity<DepartmentDTO> createNewDepartment(@RequestBody @Valid DepartmentDTO departmentDTO) {
        DepartmentDTO newDepartment = departmentService.createNewEmployee(departmentDTO);
        return new ResponseEntity<>(newDepartment,HttpStatus.CREATED);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<DepartmentDTO> updateDepartmentByID(@RequestBody @Valid DepartmentDTO departmentDTO, @PathVariable Long id) {
        DepartmentDTO updatedDepartment = departmentService.updateDepartmentByID(departmentDTO, id);
        return ResponseEntity.ok(updatedDepartment);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Boolean> deleteDepartmentByID(@PathVariable Long id) {
        boolean isDeleted = departmentService.deleteDepartmentByID(id);
        return ResponseEntity.ok(isDeleted);
    }
}
