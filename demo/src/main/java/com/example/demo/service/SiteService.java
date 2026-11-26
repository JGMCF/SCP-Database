package com.example.demo.service;

import java.math.BigDecimal;
import java.util.List;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.entities.Site;
import com.example.demo.repository.SiteRepository;
import com.example.demo.specification.SiteSpecs;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SiteService extends BaseService<Site, Long> {

    private final SiteRepository siteRepository;

    public SiteService(SiteRepository siteRepository) {
        this.siteRepository = siteRepository;
    }

    @Override
    protected JpaRepository<Site, Long> getRepository() {
        return siteRepository;
    }

    // Cria um novo site
    @Transactional
    public Site createSite(Site site) {
        return siteRepository.save(site);
    }

    // Busca site por ID
    @Transactional(readOnly = true)
    public Site findSite(Long siteId) {
        return siteRepository.findById(siteId)
                .orElseThrow(() -> new ResourceNotFoundException("Site não encontrado com o ID: " + siteId));
    }

    // Filtro dinâmico sem .where()
    @Transactional(readOnly = true)
    public List<Site> filterSites(String siteCodename, BigDecimal latitude, BigDecimal longitude) {
        Specification<Site> spec = Specification.unrestricted();

        if (siteCodename != null && !siteCodename.isBlank()) {
            spec = spec.and(SiteSpecs.hasCodenameContaining(siteCodename));
        }
        if (latitude != null) {
            spec = spec.and(SiteSpecs.hasLatitude(latitude));
        }
        if (longitude != null) {
            spec = spec.and(SiteSpecs.hasLongitude(longitude));
        }

        return siteRepository.findAll(spec);
    }

    // Atualização parcial unificada (PATCH)
    @Transactional
    public Site updateSite(Long siteId, Site siteDetails) {
        Site site = findSite(siteId);

        if (siteDetails.getSiteCodename() != null) {
            site.setSiteCodename(siteDetails.getSiteCodename());
        }
        if (siteDetails.getLatitude() != null) {
            site.setLatitude(siteDetails.getLatitude());
        }
        if (siteDetails.getLongitude() != null) {
            site.setLongitude(siteDetails.getLongitude());
        }

        return siteRepository.save(site);
    }

    // Deleta um site por ID
    @Transactional
    public void deleteSite(Long siteId) {
        Site site = findSite(siteId);
        siteRepository.delete(site);
    }
}