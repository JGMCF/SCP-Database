package com.example.demo.repository;

import com.example.demo.model.entities.Creature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CreatureRepository extends JpaRepository<Creature, Long>, JpaSpecificationExecutor<Creature> {}