package com.example.demo.specification;

import com.example.demo.model.entities.Agent;
import com.example.demo.model.enums.AgentRole;
import org.springframework.data.jpa.domain.Specification;

public class AgentSpecs {

    public static Specification<Agent> hasFirstNameContaining(String firstName) {
        return (root, query, cb) -> (firstName == null || firstName.isBlank())
                ? null
                : cb.like(cb.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%");
    }

    public static Specification<Agent> hasLastNameContaining(String lastName) {
        return (root, query, cb) -> (lastName == null || lastName.isBlank())
                ? null
                : cb.like(cb.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%");
    }

    public static Specification<Agent> hasWorksAt(Long worksAt) {
        return (root, query, cb) -> worksAt == null
                ? null
                : cb.equal(root.get("worksAt"), worksAt);
    }

    public static Specification<Agent> hasMemberOf(Long memberOf) {
        return (root, query, cb) -> memberOf == null
                ? null
                : cb.equal(root.get("memberOf"), memberOf);
    }

    public static Specification<Agent> hasSquadRole(AgentRole squadRole) {
        return (root, query, cb) -> squadRole == null
                ? null
                : cb.equal(root.get("squadRole"), squadRole);
    }
}