package com.docker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.docker.model.Employee;
import com.docker.repo.EmployeeRepository;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeRepository repository;

	public EmployeeController(EmployeeRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public List<Employee> getAll() {
		return repository.findAll();
	}

	@PostMapping
	public Employee create(@RequestBody Employee employee) {
		return repository.save(employee);
	}

	@GetMapping("/{id}")
	public Employee getOne(@PathVariable Long id) {
		return repository.findById(id).orElse(null);
	}

	@PutMapping("/{id}")
	public Employee update(@PathVariable Long id, @RequestBody Employee employee) {
		employee.setId(id);
		return repository.save(employee);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		repository.deleteById(id);
		return "Deleted ID: " + id;
	}
}
