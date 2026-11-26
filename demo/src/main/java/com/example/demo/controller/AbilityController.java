package com.example.demo.controller;

import java.util.List;

import com.example.demo.model.entities.Ability;
import com.example.demo.model.entities.CreatureAbility;
import com.example.demo.model.enums.CreatureType;
import com.example.demo.service.AbilityService;
import com.example.demo.service.CreatureAbilityService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/creatures/{creatureId}/abilities")
public class AbilityController {

    private final AbilityService abilityService;
    private final CreatureAbilityService creatureAbilityService;

    public AbilityController(AbilityService abilityService, CreatureAbilityService creatureAbilityService) {
        this.abilityService = abilityService;
        this.creatureAbilityService = creatureAbilityService;
    }

    // ==========================================
    // Habilidade
    // ==========================================

    // Cria uma nova habilidade
    @PostMapping
    public ResponseEntity<Ability> createAbility(@RequestBody Ability ability) {
        Ability savedAbility = abilityService.createAbility(ability);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedAbility);
    }

    // Deleta uma habilidade por ID
    @DeleteMapping("/{abilityId}")
    public ResponseEntity<Void> deleteAbility(
            @PathVariable Long creatureId,
            @PathVariable Long abilityId) {

        abilityService.deleteAbility(creatureId, abilityId);
        return ResponseEntity.noContent().build();
    }

    // Busca habilidade por ID
    @GetMapping("/{abilityId}")
    public ResponseEntity<Ability> getAbility(
            @PathVariable Long creatureId,
            @PathVariable Long abilityId) {

        Ability ability = abilityService.findAbility(creatureId, abilityId);
        return ResponseEntity.ok(ability);
    }

    // Filtro de pesquisa de habilidades
    @GetMapping("/search")
    public ResponseEntity<List<Ability>> searchAbilities(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer frequency,
            @RequestParam(required = false) CreatureType type) {

        List<Ability> abilities = abilityService.filterAbilities(name, frequency, type);
        return ResponseEntity.ok(abilities);
    }

    // Atualiza os dados da habilidade (PATCH unificado)
    @PatchMapping("/{abilityId}")
    public ResponseEntity<Ability> updateAbility(
            @PathVariable Long creatureId,
            @PathVariable Long abilityId,
            @RequestBody Ability abilityDetails) {

        Ability updatedAbility = abilityService.updateAbility(creatureId, abilityId, abilityDetails);
        return ResponseEntity.ok(updatedAbility);
    }

    // ==========================================
    // Relacao Criatura-Habilidade
    // ==========================================

    // Busca relacao
    @GetMapping("/{abilityId}/relation")
    public ResponseEntity<CreatureAbility> getCreatureAbilityRelation(
            @PathVariable Long creatureId,
            @PathVariable Long abilityId) {

        CreatureAbility relation = creatureAbilityService.findCreatureAbilityRelation(creatureId, abilityId);
        return ResponseEntity.ok(relation);
    }

    // Cria nova relacao
    @PostMapping("/{abilityId}/relation")
    public ResponseEntity<Void> addCreatureAbilityRelation(
            @PathVariable Long creatureId,
            @PathVariable Long abilityId) {

        creatureAbilityService.addCreatureAbilityRelation(creatureId, abilityId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // Deleta uma relacao
    @DeleteMapping("/{abilityId}/relation")
    public ResponseEntity<Void> removeCreatureAbilityRelation(
            @PathVariable Long creatureId,
            @PathVariable Long abilityId) {

        creatureAbilityService.removeCreatureAbilityRelation(creatureId, abilityId);
        return ResponseEntity.noContent().build();
    }
}