package com.example.demo.controller;

import java.math.BigDecimal;
import java.util.List;

import com.example.demo.model.entities.Site;
import com.example.demo.service.SiteService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sites")
public class SiteController {

    private final SiteService siteService;

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    // Cria um novo site
    @PostMapping
    public ResponseEntity<Site> createSite(@RequestBody Site site) {
        Site savedSite = siteService.createSite(site);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedSite);
    }

    // Deleta um site por ID
    @DeleteMapping("/{siteId}")
    public ResponseEntity<Void> deleteSite(@PathVariable Long siteId) {
        siteService.deleteSite(siteId);
        return ResponseEntity.noContent().build();
    }

    // Busca site por ID
    @GetMapping("/{siteId}")
    public ResponseEntity<Site> getSite(@PathVariable Long siteId) {
        Site site = siteService.findSite(siteId);
        return ResponseEntity.ok(site);
    }

    // Filtro de pesquisa de sites
    @GetMapping("/search")
    public ResponseEntity<List<Site>> searchSites(
            @RequestParam(required = false) String siteCodename,
            @RequestParam(required = false) BigDecimal latitude,
            @RequestParam(required = false) BigDecimal longitude) {

        List<Site> sites = siteService.filterSites(siteCodename, latitude, longitude);
        return ResponseEntity.ok(sites);
    }

    // Atualiza os dados do site (PATCH unificado)
    @PatchMapping("/{siteId}")
    public ResponseEntity<Site> updateSite(
            @PathVariable Long siteId,
            @RequestBody Site siteDetails) {

        Site updatedSite = siteService.updateSite(siteId, siteDetails);
        return ResponseEntity.ok(updatedSite);
    }
}