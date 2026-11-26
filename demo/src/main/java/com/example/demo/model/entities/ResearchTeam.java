package com.example.demo.model.entities;

import java.util.List;
import com.example.demo.model.enums.ResearchType; 

import jakarta.persistence.*;

@Entity 
@Table(name = "research_team")
public class ResearchTeam {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "team_id")
    private Long teamId;

    @Column(name = "competence_level")
    private Integer competenceLevel;

    @ElementCollection(targetClass = ResearchType.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
        name = "research_team_specialties", 
        joinColumns = @JoinColumn(name = "team_id")
    )
    @Column(name = "research_affinities")
    private List<ResearchType> researchAffinities;

    @Column(name = "site_id", nullable = false) 
    private Long siteId;

    public ResearchTeam() {}

    public ResearchTeam(Integer competenceLevel, List<ResearchType> researchAffinities, Long siteId) {
        this.competenceLevel = competenceLevel;
        this.researchAffinities = researchAffinities;
        this.siteId = siteId;
    }

    public Long getTeamId() {
        return teamId;
    }

    public void setTeamId(Long teamId) {
        this.teamId = teamId;
    }

    public Integer getCompetenceLevel() {
        return competenceLevel;
    }

    public void setCompetenceLevel(Integer competenceLevel) {
        this.competenceLevel = competenceLevel;
    }

    public List<ResearchType> getResearchAffinities() {
        return researchAffinities;
    }

    public void setResearchAffinities(List<ResearchType> researchAffinities) {
        this.researchAffinities = researchAffinities;
    }

    public Long getSiteId() {
        return siteId;
    }

    public void setSiteId(Long siteId) {
        this.siteId = siteId;
    }
}