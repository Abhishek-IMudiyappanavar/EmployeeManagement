package com.cfs.EmployeeMgmt.repository;

import com.cfs.EmployeeMgmt.entity.Department;
import com.cfs.EmployeeMgmt.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department,Integer> {
}
