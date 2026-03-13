package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;

import java.util.List;
import java.util.Map;


@JsonIgnoreProperties(ignoreUnknown = true)
public class CountryResponseDto {

    @JsonProperty("name")
    private Name name;

    @JsonProperty("capital")
    private List<String> capital;

    @JsonProperty("population")
    private Long population;

    @JsonProperty("region")
    private String region;

    @JsonProperty("languages")
    private Map<String, String> languages;

    public Name getName() { return name; }

    public void setName(Name name) {
        this.name = name;
    }
    public List<String> getCapital() { return capital; }

        public void setCapital(List<String> capital) {
            this.capital = capital;
        }
    public Long getPopulation() { return population; }

    public void setPopulation(Long population) {
        this.population = population;
    }
    public String getRegion() { return region; }

    public void setRegion(String region) {
        this.region = region;
    }
    public Map<String, String> getLanguages() { return languages; }

    public void setLanguages(Map<String, String> languages) {
        this.languages = languages;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Name {
        @JsonProperty("common")
        private String common;

        @JsonProperty("official")
        private String official;

        public String getCommon() { return common; }
        public String getOfficial() { return official; }

        public void setCommon(String common) {
            this.common = common;
        }

        public void setOfficial(String official) {
            this.official = official;
        }
    }
}