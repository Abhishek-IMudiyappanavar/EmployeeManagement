package com.cfs.EmployeeMgmt.service;

import com.cfs.EmployeeMgmt.entity.Department;
import com.cfs.EmployeeMgmt.entity.Employee;
import com.cfs.EmployeeMgmt.exception.ResourceNotFoundException;
import com.cfs.EmployeeMgmt.repository.DepartmentRepository;
import com.cfs.EmployeeMgmt.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.file.ReadOnlyFileSystemException;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }


    @Override
    public Employee saveEmployee(Integer id, Employee employee) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id"));
        employee.setDepartment(department);
        return employeeRepository.save(employee);
    }

    @Override
    @Transactional(readOnly = true)         //why this?
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id : "+id));
    }

    @Override
    @Transactional(readOnly = true)                                             //why this?
    public Employee updateEmployee(Integer id, Employee employee) {
        Employee existingEmployee = employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+id));
        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());

        if(employee.getDepartment()!=null && employee.getDepartment().getId()!=null){
            Department department= departmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Department not found with id : "+id));
            existingEmployee.setDepartment(department);
        }
        existingEmployee.setSalary(employee.getSalary());
        return employeeRepository.save(existingEmployee);
    }

    @Override
    public void deleteEmployee(Integer id) {
        Employee existingEmployee = employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+id));
        employeeRepository.deleteById(id);
        System.out.println("Employee successfully removed (id): "+id);
    }
}
