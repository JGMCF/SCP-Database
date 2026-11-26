package com.example.demo.service;

import java.util.List;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.entities.Employee;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.specification.EmployeeSpecs;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeService extends BaseService<Employee, Long> {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    protected JpaRepository<Employee, Long> getRepository() {
        return employeeRepository;
    }

    // Cria um novo funcionário
    @Transactional
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Busca funcionário por ID
    @Transactional(readOnly = true)
    public Employee findEmployee(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado com o ID: " + employeeId));
    }

    // Filtro dinâmico sem .where()
    @Transactional(readOnly = true)
    public List<Employee> filterEmployees(String firstName, String lastName, String cpf, Long worksAt) {
        Specification<Employee> spec = Specification.unrestricted();

        if (firstName != null && !firstName.isBlank()) {
            spec = spec.and(EmployeeSpecs.hasFirstNameContaining(firstName));
        }
        if (lastName != null && !lastName.isBlank()) {
            spec = spec.and(EmployeeSpecs.hasLastNameContaining(lastName));
        }
        if (cpf != null && !cpf.isBlank()) {
            spec = spec.and(EmployeeSpecs.hasCpf(cpf));
        }
        if (worksAt != null) {
            spec = spec.and(EmployeeSpecs.hasWorksAt(worksAt));
        }

        return employeeRepository.findAll(spec);
    }

    // Atualização parcial unificada (PATCH)
    @Transactional
    public Employee updateEmployee(Long employeeId, Employee employeeDetails) {
        Employee employee = findEmployee(employeeId);

        if (employeeDetails.getCpf() != null) {
            employee.setCpf(employeeDetails.getCpf());
        }
        if (employeeDetails.getWorksAt() != null) {
            employee.setWorksAt(employeeDetails.getWorksAt());
        }
        if (employeeDetails.getFirstName() != null) {
            employee.setFirstName(employeeDetails.getFirstName());
        }
        if (employeeDetails.getLastName() != null) {
            employee.setLastName(employeeDetails.getLastName());
        }
        if (employeeDetails.getSalary() > 0) {
            employee.setSalary(employeeDetails.getSalary());
        }

        return employeeRepository.save(employee);
    }

    // Deleta um funcionário por ID
    @Transactional
    public void deleteEmployee(Long employeeId) {
        Employee employee = findEmployee(employeeId);
        employeeRepository.delete(employee);
    }
}