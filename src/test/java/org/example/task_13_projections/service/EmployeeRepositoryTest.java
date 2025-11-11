package org.example.task_13_projections.service;

import org.example.task_13_projections.entity.Department;
import org.example.task_13_projections.entity.Employee;
import org.example.task_13_projections.repository.DepartmentRepo;
import org.example.task_13_projections.repository.EmployeeProjection;
import org.example.task_13_projections.repository.EmployeeRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepo employeeRepository;

    @Autowired
    private DepartmentRepo departmentRepository;

    @Test
    void saveAndFindEmployeeTest() {
        Department department = new Department("Department1");
        departmentRepository.save(department);
        Employee employee = new Employee("Alex", "Roz", "Developer", 10000.0, department);
        Employee saved = employeeRepository.save(employee);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getFirstName()).isEqualTo("Alex");
    }

    @Test
    void findAllProjectedTest() {
        Department department = new Department("Department1");
        departmentRepository.save(department);
        Employee employee = new Employee("Alex", "Roz", "Developer", 10000.0, department);
        employeeRepository.save(employee);
        List<EmployeeProjection> projections = employeeRepository.findAllProjection();

        assertThat(projections).hasSize(1);
        EmployeeProjection proj = projections.get(0);
        assertThat(proj.getFullName()).isEqualTo("Alex Roz");
        assertThat(proj.getPosition()).isEqualTo("Developer");
        assertThat(proj.getDepartmentName()).isEqualTo("Department1");
    }

    @Test
    void findEmployeeByIdTest() {
        Department department = new Department("Department1");
        departmentRepository.save(department);
        Employee employee = new Employee("Alex", "Roz", "Developer", 10000.0, department);
        Employee saved = employeeRepository.save(employee);
        Optional<Employee> found = employeeRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getFirstName()).isEqualTo("Alex");
    }
}
