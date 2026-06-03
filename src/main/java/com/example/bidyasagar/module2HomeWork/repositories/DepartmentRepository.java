package com.example.bidyasagar.module2HomeWork.repositories;

import com.example.bidyasagar.module2HomeWork.entities.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
}
