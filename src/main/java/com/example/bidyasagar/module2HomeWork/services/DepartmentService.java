package com.example.bidyasagar.module2HomeWork.services;

import com.example.bidyasagar.module2HomeWork.dto.DepartmentDTO;
import com.example.bidyasagar.module2HomeWork.entities.DepartmentEntity;
import com.example.bidyasagar.module2HomeWork.exception.ResourceNotFoundException;
import com.example.bidyasagar.module2HomeWork.repositories.DepartmentRepository;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    public DepartmentService(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }


    public Optional<DepartmentDTO> getDepartmentByID(Long id) {

        return departmentRepository
                .findById(id)
                .map(departmentEntity -> modelMapper.map(departmentEntity, DepartmentDTO.class));
    }

    public List<DepartmentDTO> getAllDepartments() {

        List<DepartmentEntity> allDepartments = departmentRepository.findAll();
        return allDepartments
                .stream()
                .map(departmentEntity -> modelMapper.map(departmentEntity, DepartmentDTO.class))
                .collect(Collectors.toList());
    }

    public void isDepartmentExistById(Long id) {
        boolean isExist = departmentRepository.existsById(id);
        if(!isExist) throw new ResourceNotFoundException("Department was not found with id: "+id);
    }

    public DepartmentDTO createNewEmployee(@Valid DepartmentDTO departmentDTO) {
        DepartmentEntity departmentEntity = departmentRepository.save(modelMapper.map(departmentDTO, DepartmentEntity.class));
        return modelMapper.map(departmentEntity, DepartmentDTO.class);
    }

    public DepartmentDTO updateDepartmentByID(@Valid DepartmentDTO departmentDTO, Long id) {
        isDepartmentExistById(id);
        DepartmentEntity departmentEntity = modelMapper.map(departmentDTO, DepartmentEntity.class);
        departmentEntity.setId(id);
        DepartmentEntity savedDepartment = departmentRepository.save(departmentEntity);
        return modelMapper.map(savedDepartment, DepartmentDTO.class);
    }

    public boolean deleteDepartmentByID(Long id) {
        isDepartmentExistById(id);
        departmentRepository.deleteById(id);
        return true;
    }
}
