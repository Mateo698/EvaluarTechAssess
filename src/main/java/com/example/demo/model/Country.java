package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;



@Entity
@Table(name = "countries")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "common_name", nullable = false)
    private String commonName;

    @Column(name = "official_name", nullable = false)
    private String officialName;

    @Column(nullable = false)
    private String capital;

    @Column(nullable = false)
    private Long population;

    @Column(nullable = false)
    private String region;

    public Country() {}

    public Country(String commonName, String officialName, String capital, Long population, String region) {
        this.commonName = commonName;
        this.officialName = officialName;
        this.capital = capital;
        this.population = population;
        this.region = region;
    }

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
}