package com.cognizant.ormlearn.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cognizant.ormlearn.model.Country;
import com.cognizant.ormlearn.repository.CountryRepository;
import com.cognizant.ormlearn.service.exception.CountryNotFoundException;

import jakarta.transaction.Transactional;

@Service
public class CountryService {

    @Autowired
    private CountryRepository countryRepository;

    // 1. Get all countries
    @Transactional
    public List<Country> getAllCountries() {
        return countryRepository.findAll();
    }

    // 2. Find country by code
    @Transactional
    public Country findCountryByCode(String code) throws CountryNotFoundException {
        return countryRepository.findById(code)
                .orElseThrow(() -> new CountryNotFoundException("Country with code " + code + " not found"));
    }

    // 3. Add new country
    @Transactional
    public void addCountry(Country country) {
        countryRepository.save(country);
    }

    // 4. Update country
    @Transactional
    public void updateCountry(String code, String name) throws CountryNotFoundException {
    	Optional<Country> result = countryRepository.findById(code);

        if (!result.isPresent()) {
            throw new CountryNotFoundException("Country with code " + code + " not found.");
        }

        Country country = result.get();
        country.setName(name); // Update the name

        countryRepository.save(country); // Persist updated country
    }


    @Transactional
    public List<Country> searchCountries(String partialName) {
        return countryRepository.findByNameContainingIgnoreCase(partialName);
    }

    @Transactional
    public void deleteCountry(String code) {
        countryRepository.deleteById(code);
    }
    public List<Country> searchCountriesSorted(String keyword) {
        return countryRepository.findByNameContainingOrderByNameAsc(keyword);
    }

    public List<Country> searchCountriesStartingWith(String prefix) {
        return countryRepository.findByNameStartingWith(prefix);
    }


}
