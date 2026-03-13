package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

public class CountrySavedResponseDto {
    private Long id;
    private String commonName;
    private String officialName;
    private String capital;
    private Long population;
    private String region;
    private Map<String, String> languages;

    public CountrySavedResponseDto() {}

    public CountrySavedResponseDto(Long id, String commonName, String officialName, String capital, Long population, String region, Map<String, String> languages) {
        this.id = id;
        this.commonName = commonName;
        this.officialName = officialName;
        this.capital = capital;
        this.population = population;
        this.region = region;
        this.languages = languages;
    }

    public static CountrySavedResponseDto builder() { return new CountrySavedResponseDto(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCommonName() { return commonName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }

    public String getOfficialName() { return officialName; }
    public void setOfficialName(String officialName) { this.officialName = officialName; }

    public String getCapital() { return capital; }
    public void setCapital(String capital) { this.capital = capital; }

    public Long getPopulation() { return population; }
    public void setPopulation(Long population) { this.population = population; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public Map<String, String> getLanguages() { return languages; }
    public void setLanguages(Map<String, String> languages) { this.languages = languages; }
}