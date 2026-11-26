package com.example.demo.specification;

import com.example.demo.model.entities.Creature;
import com.example.demo.model.enums.CreatureClass;
import com.example.demo.model.enums.CreatureType;
import org.springframework.data.jpa.domain.Specification;

public class CreatureSpecs {

    public static Specification<Creature> hasType(CreatureType type) {
        return (root, query, cb) -> type == null ? null : cb.equal(root.get("type"), type);
    }

    public static Specification<Creature> hasClass(CreatureClass creatureClass) {
        return (root, query, cb) -> creatureClass == null ? null : cb.equal(root.get("creatureClass"), creatureClass);
    }

    public static Specification<Creature> hasSiteId(Long siteId) {
        return (root, query, cb) -> siteId == null ? null : cb.equal(root.get("siteId"), siteId);
    }

    public static Specification<Creature> hasNumberCode(Integer numberCode) {
        return (root, query, cb) -> numberCode == null ? null : cb.equal(root.get("numberCode"), numberCode);
    }
}