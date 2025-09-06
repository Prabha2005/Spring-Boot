package com.example.hello_rest_demo.controller;

import com.example.hello_rest_demo.model.Country;
import com.example.hello_rest_demo.service.CountryService;
import com.example.hello_rest_demo.service.exception.CountryNotFoundException;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CountryController {

    @Autowired
    @Qualifier("in")
    private Country country;

    @GetMapping("/country")
    public Country getCountryIndia() {
        return country;
    }
    
    @Autowired
    @Qualifier("countryList")
    private List<Country> countryList;

    @GetMapping("/countries")
    public List<Country> getAllCountries() {
        return countryList;
    }
    
    @Autowired
    private CountryService countryService;
    
    
    @GetMapping("/countries/{code}")
    public Country getCountryByCode(@PathVariable String code) throws CountryNotFoundException {
        return countryService.getCountry(code);
    }

}


