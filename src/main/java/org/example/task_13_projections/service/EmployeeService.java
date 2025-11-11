package org.example.task_13_projections.service;

import org.example.task_13_projections.entity.Employee;
import org.example.task_13_projections.exception.EmployeeNotFoundException;
import org.example.task_13_projections.repository.EmployeeProjection;
import org.example.task_13_projections.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepo employeeRepo;

    @Transactional
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

    @Transactional
    public Employee getEmployee(int id) {
        return employeeRepo.findById(id).orElseThrow(()->new EmployeeNotFoundException("Employee not found with id " + id));
    }

    @Transactional
    public List<EmployeeProjection> gedAllEmployeeProjection() {
        return employeeRepo.findAllProjection();
    }

    @Transactional
    public List<EmployeeProjection> gedEmployeeProjection(int id) {
       return employeeRepo.findByIdProjection(id);
    }

    @Transactional
    public Employee saveEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    @Transactional
    public Employee updateEmployee(Employee employee) {
        Employee newEmployee = employeeRepo.findById(employee.getId()).orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id " + employee.getId()));
        if (employee.getFirstName() != null) newEmployee.setFirstName(employee.getFirstName());
        if (employee.getLastName() != null) newEmployee.setLastName(employee.getLastName());
        if (employee.getPosition() != null) newEmployee.setPosition(employee.getPosition());
        if (employee.getSalary() != null) newEmployee.setSalary(employee.getSalary());
        if (employee.getDepartment() != null) newEmployee.setDepartment(employee.getDepartment());
        return employeeRepo.save(newEmployee);
    }

    @Transactional
    public void deleteEmployee(int id) {
        if (employeeRepo.findById(id).isPresent()) employeeRepo.deleteById(id);
        else throw new EmployeeNotFoundException("Employee not found with id " + id);
    }




}
