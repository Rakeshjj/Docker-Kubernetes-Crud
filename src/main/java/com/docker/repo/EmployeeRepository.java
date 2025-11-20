package com.docker.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.docker.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
