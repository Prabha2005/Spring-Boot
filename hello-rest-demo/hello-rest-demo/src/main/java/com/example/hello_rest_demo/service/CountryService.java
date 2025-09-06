package com.example.hello_rest_demo.service;

import com.example.hello_rest_demo.model.Country;
import com.example.hello_rest_demo.service.exception.CountryNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryService {

    @Autowired
    @Qualifier("countryList")
    private List<Country> countryList;

    public Country getCountry(String code) {
    	for (Country country : countryList) {
    	    if (country.getCode().equalsIgnoreCase(code)) {
    	        return country;
    	    }
    	}
    	throw new CountryNotFoundException();

    }
}

