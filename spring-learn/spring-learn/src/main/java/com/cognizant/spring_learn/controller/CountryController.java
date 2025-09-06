package com.cognizant.spring_learn.controller;

import com.cognizant.spring_learn.Country;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class CountryController {

    @GetMapping("/countries")
    public List<Country> getAllCountries() {
        List<Country> countries = new ArrayList<>();
        countries.add(createCountry("IN", "India"));
        countries.add(createCountry("US", "United States"));
        countries.add(createCountry("DE", "Germany"));
        countries.add(createCountry("JP", "Japan"));
        return countries;
    }

    private Country createCountry(String code, String name) {
        Country country = new Country();
        country.setCode(code);
        country.setName(name);
        return country;
    }
}
