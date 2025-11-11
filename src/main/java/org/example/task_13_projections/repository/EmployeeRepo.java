package org.example.task_13_projections.repository;

import org.example.task_13_projections.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Integer> {

    @Query("SELECT CONCAT(e.firstName, ' ' , e.lastName) AS fullName, e.position AS position, e.department.name AS departmentName FROM Employee e WHERE e.id = :id ")
    List<EmployeeProjection> findByIdProjection(@Param("id") int id);

    @Query("SELECT CONCAT(e.firstName, ' ' , e.lastName) AS fullName, e.position AS position, e.department.name AS departmentName FROM Employee e")
    List<EmployeeProjection> findAllProjection();

}

