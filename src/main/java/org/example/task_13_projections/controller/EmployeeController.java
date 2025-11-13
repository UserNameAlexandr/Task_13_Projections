package org.example.task_13_projections.controller;

import lombok.AllArgsConstructor;
import org.example.task_13_projections.entity.Department;
import org.example.task_13_projections.entity.Employee;
import org.example.task_13_projections.exception.DepartmentNotFoundException;
import org.example.task_13_projections.repository.EmployeeProjection;
import org.example.task_13_projections.service.DepartmentService;
import org.example.task_13_projections.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/home/employees")
public class EmployeeController {

    private EmployeeService employeeService;
    private DepartmentService departmentService;

    @GetMapping()
    public ResponseEntity<List<EmployeeProjection>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.gedAllEmployeeProjection());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> findId(@PathVariable int id) {
        return ResponseEntity.ok(employeeService.getEmployee(id));
    }


    @PostMapping("/new")
    public ResponseEntity<Employee> save(@RequestBody Employee employee, @RequestParam(defaultValue = "-1") Integer id_department) {
         Department department = departmentService.getDepartment(id_department);
        if (department == null || id_department == -1 ) {
            throw new DepartmentNotFoundException("Department not found");
        }else {
            employee.setDepartment(department);
        }
        return ResponseEntity.ok(employeeService.saveEmployee(employee));
    }


    @PutMapping("/{id}/edit")
    public ResponseEntity<Employee> update(@PathVariable int id, @RequestBody Employee employee) {
        employee.setId(id);
        return ResponseEntity.ok(employeeService.updateEmployee(employee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok().build();
    }


}
