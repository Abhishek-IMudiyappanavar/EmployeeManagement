package com.cfs.EmployeeMgmt.service;

import com.cfs.EmployeeMgmt.entity.Department;

import java.util.List;

public interface DepartmentService {
    Department saveDepartment(Department department);
    List<Department> getAllDepartment();
    Department getDepartmentById(Integer id);
}
