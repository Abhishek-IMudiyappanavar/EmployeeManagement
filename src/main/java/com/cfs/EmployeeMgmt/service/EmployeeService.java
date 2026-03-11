package com.cfs.EmployeeMgmt.service;

import com.cfs.EmployeeMgmt.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee saveEmployee(Integer id, Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(Integer id);
    Employee updateEmployee(Integer id, Employee employee);
    void deleteEmployee(Integer id);

}
