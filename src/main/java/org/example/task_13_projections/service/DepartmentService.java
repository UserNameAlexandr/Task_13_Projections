package org.example.task_13_projections.service;

import lombok.AllArgsConstructor;
import org.example.task_13_projections.entity.Department;
import org.example.task_13_projections.exception.DepartmentNotFoundException;
import org.example.task_13_projections.repository.DepartmentRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@AllArgsConstructor
@Service
public class DepartmentService {

    private DepartmentRepo departmentRepo;

    @Transactional
    public List<Department> getDepartments() {
        return departmentRepo.findAll();
    }

    @Transactional
    public Department getDepartment(int id) {
        return departmentRepo.findById(id).orElseThrow(() -> new DepartmentNotFoundException("Department not found"));
    }

    @Transactional
    public Department saveDepartment(Department department) {
        return departmentRepo.save(department);
    }
    @Transactional
    public Department updateDepartment(Department department) {
        Department upDepartment = departmentRepo.findById(department.getId()).orElseThrow(() -> new DepartmentNotFoundException("Department not found with id " + department.getId()));
        if (department.getName() != null) upDepartment.setName(department.getName());
        return departmentRepo.save(upDepartment);
    }

    @Transactional
    public void deleteDepartment(int id) {
        if (departmentRepo.findById(id).isPresent()) departmentRepo.deleteById(id);
        else throw new DepartmentNotFoundException("Department not found with id " + id);
    }

}
