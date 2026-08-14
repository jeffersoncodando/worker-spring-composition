package com.jeffersoncodando.worker.repositories;

import com.jeffersoncodando.worker.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
