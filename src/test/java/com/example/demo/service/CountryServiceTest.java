package com.example.demo.service;

import com.example.demo.dto.CountryResponseDto;
import com.example.demo.dto.CountrySavedResponseDto;
import com.example.demo.model.Country;
import com.example.demo.repository.CountryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CountryServiceTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private CountryRepository countryRepository;

    @InjectMocks
    private CountryService countryService;

    private CountryResponseDto mockResponseDto;
    private Country mockCountry;

    @BeforeEach
    void setUp() {
        countryService.baseUrl = "https://restcountries.com/v3.1";

        CountryResponseDto.Name name = new CountryResponseDto.Name();
        name.setCommon("Colombia");
        name.setOfficial("Republic of Colombia");

        mockResponseDto = new CountryResponseDto();
        mockResponseDto.setName(name);
        mockResponseDto.setCapital(List.of("Bogotá"));
        mockResponseDto.setPopulation(51000000L);
        mockResponseDto.setRegion("Americas");

        mockCountry = new Country("Colombia", "Republic of Colombia", "Bogotá", 51000000L, "Americas");
        mockCountry.setId(1L);
    }

    @Test
    void fetchAndSaveCountry_newCountry_returns201() {
        when(restTemplate.getForObject(anyString(), eq(CountryResponseDto[].class)))
                .thenReturn(new CountryResponseDto[]{mockResponseDto});
        when(countryRepository.findByCommonName("Colombia")).thenReturn(Optional.empty());
        when(countryRepository.save(any(Country.class))).thenReturn(mockCountry);

        Map<String, Object> result = countryService.fetchAndSaveCountry("Colombia");

        assertEquals(201, result.get("status"));
        assertNotNull(result.get("data"));
        verify(countryRepository, times(1)).save(any(Country.class));
    }

    @Test
    void fetchAndSaveCountry_existingCountry_returns200() {
        when(restTemplate.getForObject(anyString(), eq(CountryResponseDto[].class)))
                .thenReturn(new CountryResponseDto[]{mockResponseDto});
        when(countryRepository.findByCommonName("Colombia")).thenReturn(Optional.of(mockCountry));
        when(countryRepository.save(any(Country.class))).thenReturn(mockCountry);

        Map<String, Object> result = countryService.fetchAndSaveCountry("Colombia");

        assertEquals(200, result.get("status"));
        assertNotNull(result.get("data"));
        verify(countryRepository, times(1)).save(any(Country.class));
    }

    @Test
    void fetchAndSaveCountry_countryNotFound_returns404() {
        when(restTemplate.getForObject(anyString(), eq(CountryResponseDto[].class)))
                .thenThrow(HttpClientErrorException.NotFound.class);

        Map<String, Object> result = countryService.fetchAndSaveCountry("invalidcountry");

        assertEquals(404, result.get("status"));
        assertNotNull(result.get("message"));
        verify(countryRepository, never()).save(any(Country.class));
    }

    @Test
    void getCountryById_existingId_returnsCountry() {
        when(countryRepository.findById(1L)).thenReturn(Optional.of(mockCountry));

        CountrySavedResponseDto result = countryService.getCountryById(1L);

        assertNotNull(result);
        assertEquals("Colombia", result.getCommonName());
        assertEquals("Republic of Colombia", result.getOfficialName());
        assertEquals("Bogotá", result.getCapital());
        assertEquals(51000000L, result.getPopulation());
        assertEquals("Americas", result.getRegion());
    }

    @Test
    void getCountryById_nonExistingId_throwsException() {
        when(countryRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> countryService.getCountryById(99L));

        assertEquals("Country not found with id: 99", ex.getMessage());
    }

    @Test
    void getAllCountries_returnsAllSaved() {
        when(countryRepository.findAll()).thenReturn(List.of(mockCountry));

        List<CountrySavedResponseDto> result = countryService.getAllCountries();

        assertEquals(1, result.size());
        assertEquals("Colombia", result.get(0).getCommonName());
    }

    @Test
    void getAllCountries_emptyDatabase_returnsEmptyList() {
        when(countryRepository.findAll()).thenReturn(List.of());

        List<CountrySavedResponseDto> result = countryService.getAllCountries();

        assertTrue(result.isEmpty());
    }
}