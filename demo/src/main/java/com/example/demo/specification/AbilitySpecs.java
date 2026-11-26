package com.example.demo.specification;

import com.example.demo.model.entities.Ability;
import com.example.demo.model.enums.CreatureType;
import org.springframework.data.jpa.domain.Specification;

public class AbilitySpecs {

    public static Specification<Ability> hasNameContaining(String name) {
        return (root, query, cb) -> (name == null || name.isBlank())
                ? null
                : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Ability> hasFrequency(Integer frequency) {
        return (root, query, cb) -> frequency == null
                ? null
                : cb.equal(root.get("frequency"), frequency);
    }

    public static Specification<Ability> hasType(CreatureType type) {
        return (root, query, cb) -> type == null
                ? null
                : cb.equal(root.get("type"), type);
    }
}