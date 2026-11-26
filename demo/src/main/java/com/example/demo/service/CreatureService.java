package com.example.demo.service;
import java.util.List;

import com.example.demo.model.entities.Creature;
import com.example.demo.model.enums.CreatureClass;
import com.example.demo.model.enums.CreatureType;
import com.example.demo.repository.CreatureRepository;
import com.example.demo.specification.CreatureSpecs;
import com.example.demo.exception.ResourceNotFoundException;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreatureService extends BaseService<Creature, Long> {

    private final CreatureRepository creatureRepository;

    public CreatureService(CreatureRepository creatureRepository) {
        this.creatureRepository = creatureRepository;
    }

    @Override
    protected JpaRepository<Creature, Long> getRepository() {
        return creatureRepository;
    }

    // Criar criatura
    @Transactional
    public Creature createCreature(Creature creature) {
        return creatureRepository.save(creature);
    }

    // Deleta uma criatura por ID
    @Transactional
    public void deleteCreature(Long creatureId) {

        Creature creature = findCreature(creatureId);
        creatureRepository.delete(creature);
    }

    // Buscar por ID
    @Transactional(readOnly = true)
    public Creature findCreature(Long creatureId) {
        return creatureRepository.findById(creatureId)
                .orElseThrow(() -> new ResourceNotFoundException("Criatura não encontrada com o ID: " + creatureId));
    }

    // Busca por filtro
   @Transactional(readOnly = true)
    public List<Creature> filterCreatures(CreatureType type, CreatureClass creatureClass, Long siteId, Integer numberCode) {

        Specification<Creature> spec = Specification.unrestricted();

        if (type != null) {
            spec = spec.and(CreatureSpecs.hasType(type));
        }
        if (creatureClass != null) {
            spec = spec.and(CreatureSpecs.hasClass(creatureClass));
        }
        if (siteId != null) {
            spec = spec.and(CreatureSpecs.hasSiteId(siteId));
        }
        if (numberCode != null) {
            spec = spec.and(CreatureSpecs.hasNumberCode(numberCode));
        }

        return creatureRepository.findAll(spec);
    }

    // Atualização parcial unificada (PATCH)
    @Transactional
    public Creature updateCreature(Long creatureId, Creature creatureDetails) {

        Creature creature = findCreature(creatureId);

        if (creatureDetails.getCodename() != null) {
            creature.setCodename(creatureDetails.getCodename());
        }
        if (creatureDetails.getNumberCode() != 0) {
            creature.setNumberCode(creatureDetails.getNumberCode());
        }
        if (creatureDetails.getType() != null) {
            creature.setType(creatureDetails.getType());
        }
        if (creatureDetails.getCreatureClass() != null) {
            creature.setCreatureClass(creatureDetails.getCreatureClass());
        }
        if (creatureDetails.getAggressivenessLevel() != null) {
            creature.setAggressivenessLevel(creatureDetails.getAggressivenessLevel());
        }
        if (creatureDetails.getDescription() != null) {
            creature.setDescription(creatureDetails.getDescription());
        }
        if (creatureDetails.getContainedIn() != null) {
            creature.setContainedIn(creatureDetails.getContainedIn());
        }

        return creatureRepository.save(creature);
    }
}