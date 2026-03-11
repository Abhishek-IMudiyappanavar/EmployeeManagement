package com.cfs.EmployeeMgmt.service;

import com.cfs.EmployeeMgmt.entity.Department;
import com.cfs.EmployeeMgmt.exception.ResourceNotFoundException;
import com.cfs.EmployeeMgmt.repository.DepartmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class DepartmentServiceImp implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public List<Department> getAllDepartment() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Integer id) {
        return departmentRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("Department not found with id ="+id));
    }

    public DepartmentServiceImp(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }
}
