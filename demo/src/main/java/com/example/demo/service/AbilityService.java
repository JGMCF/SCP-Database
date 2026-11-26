package com.example.demo.service;
import com.example.demo.exception.ResourceNotFoundException;

import com.example.demo.model.entities.Ability;
import com.example.demo.model.entities.AbilityId;

import com.example.demo.model.enums.CreatureType;

import com.example.demo.repository.AbilityRepository;

import com.example.demo.specification.AbilitySpecs;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AbilityService extends BaseService<Ability, AbilityId> {

    private final AbilityRepository abilityRepository;

    public AbilityService(AbilityRepository abilityRepository) {
        this.abilityRepository = abilityRepository;
    }

    @Override
    protected JpaRepository<Ability, AbilityId> getRepository() {
        return abilityRepository;
    }

    @Transactional
    public Ability createAbility(Ability ability) {
        return abilityRepository.save(ability);
    }

    @Transactional(readOnly = true)
    public Ability findAbility(Long creatureId, Long abilityId) {

        AbilityId id = new AbilityId(creatureId, abilityId);

        return abilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Habilidade nao encontrada"));
    }

    @Transactional(readOnly = true)
    public List<Ability> filterAbilities(String name, Integer frequency, CreatureType type) {
        Specification<Ability> spec = Specification.unrestricted();

        if (name != null && !name.isBlank()) {
            spec = spec.and(AbilitySpecs.hasNameContaining(name));
        }
        if (frequency != null) {
            spec = spec.and(AbilitySpecs.hasFrequency(frequency));
        }
        if (type != null) {
            spec = spec.and(AbilitySpecs.hasType(type));
        }

        return abilityRepository.findAll(spec);
    }

    @Transactional
    public Ability updateAbility(Long creatureId, Long abilityId, Ability abilityDetails) {
        Ability ability = findAbility(creatureId, abilityId);

        if (abilityDetails.getName() != null) {
            ability.setName(abilityDetails.getName());
        }
        if (abilityDetails.getDescription() != null) {
            ability.setDescription(abilityDetails.getDescription());
        }
        if (abilityDetails.getFrequency() != null) {
            ability.setFrequency(abilityDetails.getFrequency());
        }
        if (abilityDetails.getType() != null) {
            ability.setType(abilityDetails.getType());
        }

        return abilityRepository.save(ability);
    }

    @Transactional
    public void deleteAbility(Long creatureId, Long abilityId) {
        Ability ability = findAbility(creatureId, abilityId);
        abilityRepository.delete(ability);
    }
}