package com.example.demo.service;

import com.example.demo.dto.CountryResponseDto;
import com.example.demo.dto.CountrySavedResponseDto;
import com.example.demo.model.Country;
import com.example.demo.repository.CountryRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;

@Service
public class CountryService {

    private final CountryRepository countryRepository;

    @Value("${restcountries.api.base-url}")
    String baseUrl;
    private final RestTemplate restTemplate;

    @Autowired
    public CountryService(RestTemplate restTemplate, CountryRepository countryRepository){
        this.restTemplate = restTemplate;
        this.countryRepository = countryRepository;
    }


    public Map<String, Object> fetchAndSaveCountry(String name) {
        String url = baseUrl + "/name/" + name + "?fields=name,capital,population,region,languages";

        CountryResponseDto[] fetched;
        try {
            fetched = restTemplate.getForObject(url, CountryResponseDto[].class);
            System.out.println("Fetched countries: " + Arrays.toString(fetched));
        } catch (HttpClientErrorException.NotFound e) {
            return Map.of("status", 404, "message", "Country not found: " + name);
        } catch (HttpClientErrorException | HttpServerErrorException | ResourceAccessException e) {
            return Map.of("status", 500, "message", "External API error: " + e.getMessage());
        }

        List<CountrySavedResponseDto> result = new ArrayList<>();
        List<Boolean> isNew = new ArrayList<>();

        Arrays.stream(fetched).forEach(dto -> {
            String commonName = dto.getName().getCommon();
            Optional<Country> existing = countryRepository.findByCommonName(commonName);

            Country country;
            if (existing.isPresent()) {
                country = existing.get();
                country.setOfficialName(dto.getName().getOfficial());
                country.setCapital(dto.getCapital() != null ? dto.getCapital().get(0) : null);
                country.setPopulation(dto.getPopulation());
                country.setRegion(dto.getRegion());
                isNew.add(false);
            } else {
                country = new Country(
                        commonName,
                        dto.getName().getOfficial(),
                        dto.getCapital() != null ? dto.getCapital().get(0) : null,
                        dto.getPopulation(),
                        dto.getRegion()
                );
                isNew.add(true);
            }

            Country saved = countryRepository.save(country);
            result.add(new CountrySavedResponseDto(
                    saved.getId(),
                    saved.getCommonName(),
                    saved.getOfficialName(),
                    saved.getCapital(),
                    saved.getPopulation(),
                    saved.getRegion(),
                    null
            ));
        });

        boolean allNew = isNew.stream().allMatch(b -> b);
        int status = allNew ? 201 : 200;
        return Map.of("status", status, "data", result);
    }

    public List<CountrySavedResponseDto> getAllCountries() {
        return countryRepository.findAll().stream()
                .map(c -> new CountrySavedResponseDto(
                        c.getId(),
                        c.getCommonName(),
                        c.getOfficialName(),
                        c.getCapital(),
                        c.getPopulation(),
                        c.getRegion(),
                        null
                ))
                .toList();
    }

    public CountrySavedResponseDto getCountryById(Long id) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found with id: " + id));

        return new CountrySavedResponseDto(
                country.getId(),
                country.getCommonName(),
                country.getOfficialName(),
                country.getCapital(),
                country.getPopulation(),
                country.getRegion(),
                null
        );
    }
}