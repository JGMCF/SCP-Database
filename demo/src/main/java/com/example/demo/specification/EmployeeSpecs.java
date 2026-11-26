package com.example.demo.specification;

import com.example.demo.model.entities.Employee;
import org.springframework.data.jpa.domain.Specification;

public class EmployeeSpecs {

    public static Specification<Employee> hasFirstNameContaining(String firstName) {
        return (root, query, cb) -> (firstName == null || firstName.isBlank())
                ? null
                : cb.like(cb.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%");
    }

    public static Specification<Employee> hasLastNameContaining(String lastName) {
        return (root, query, cb) -> (lastName == null || lastName.isBlank())
                ? null
                : cb.like(cb.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%");
    }

    public static Specification<Employee> hasCpf(String cpf) {
        return (root, query, cb) -> (cpf == null || cpf.isBlank())
                ? null
                : cb.equal(root.get("cpf"), cpf);
    }

    public static Specification<Employee> hasWorksAt(Long worksAt) {
        return (root, query, cb) -> worksAt == null
                ? null
                : cb.equal(root.get("worksAt"), worksAt);
    }
}