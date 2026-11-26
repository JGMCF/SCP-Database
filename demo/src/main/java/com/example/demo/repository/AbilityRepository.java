package com.example.demo.repository;

import com.example.demo.model.entities.Ability;
import com.example.demo.model.entities.AbilityId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface AbilityRepository extends JpaRepository<Ability, AbilityId>, JpaSpecificationExecutor<Ability> {
}