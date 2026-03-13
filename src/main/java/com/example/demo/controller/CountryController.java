package com.example.demo.controller;

import com.example.demo.dto.CountrySavedResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import com.example.demo.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    private final CountryService countryService;


    @Autowired
    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping("/fetch")
    public ResponseEntity<Object> getCountryByName(@RequestParam("name") String name) {
        if (name == null || name.trim().isEmpty()) {
            return ResponseEntity.status(400).body(Map.of("error", "Country name must not be empty"));
        }

        Map<String, Object> result = countryService.fetchAndSaveCountry(name.trim());
        int status = (int) result.get("status");

        if (status == 404) {
            return ResponseEntity.status(404).body(Map.of("error", result.get("message")));
        }
        if (status == 500) {
            return ResponseEntity.status(500).body(Map.of("error", result.get("message")));
        }

        return ResponseEntity.status(status).body(result.get("data"));
    }

    @GetMapping
    public Object getAllCountries() {
        return countryService.getAllCountries();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getCountryById(@PathVariable Long id) {
        try {
            CountrySavedResponseDto country = countryService.getCountryById(id);
            return ResponseEntity.ok(country);
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        }
    }
}
