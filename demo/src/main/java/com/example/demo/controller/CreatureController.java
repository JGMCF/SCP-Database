package com.example.demo.controller;

import java.util.List;

import com.example.demo.model.entities.Creature;
import com.example.demo.model.enums.CreatureClass;
import com.example.demo.model.enums.CreatureType;
import com.example.demo.service.CreatureService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/creatures")
public class CreatureController {

    private final CreatureService creatureService;

    public CreatureController(CreatureService creatureService) {
        this.creatureService = creatureService;
    }

    // Cria uma nova criatura
    @PostMapping
    public ResponseEntity<Creature> createCreature(@RequestBody Creature creature) {
        Creature savedCreature = creatureService.createCreature(creature);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCreature);
    }

     // Deleta uma criatura por ID
    @DeleteMapping("/{creatureId}")
    public ResponseEntity<Void> deleteCreature(@PathVariable Long creatureId) {
        creatureService.deleteCreature(creatureId);
        return ResponseEntity.noContent().build();
    }
    
    // Buscar criatura por ID 
    @GetMapping("/{creatureId}")
    public ResponseEntity<Creature> getCreature(@PathVariable Long creatureId) {
        Creature creature = creatureService.findCreature(creatureId);
        return ResponseEntity.ok(creature);
    }

    // Filtro de pesquisa
    @GetMapping("/search")
    public ResponseEntity<List<Creature>> searchCreatures(
            @RequestParam(required = false) CreatureType type,
            @RequestParam(required = false) CreatureClass creatureClass,
            @RequestParam(required = false) Long siteId,
            @RequestParam(required = false) Integer numberCode) {
    
        List<Creature> creatures = creatureService.filterCreatures(type, creatureClass, siteId, numberCode);
        return ResponseEntity.ok(creatures);
    }

    // Atualiza os dados da criatura
    @PatchMapping("/{creatureId}")
    public ResponseEntity<Creature> updateCreature(
            @PathVariable Long creatureId, 
            @RequestBody Creature creatureDetails) {
        
        Creature updatedCreature = creatureService.updateCreature(creatureId, creatureDetails);
        return ResponseEntity.ok(updatedCreature);
    }

}