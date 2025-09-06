package com.county.CountryData.controller;

import com.county.CountryData.model.Country;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/countries")
public class CountryController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CountryController.class);

   /* @PostMapping
    public Country addCountry(@RequestBody @Valid Country country) {
        LOGGER.info("Start - addCountry");
        LOGGER.info("Country code: " + country.getCode());
        LOGGER.info("Country name: " + country.getName());
        return country;
    }
*/
    @PostMapping
    public Country addCountry(@RequestBody @Valid Country country) {
        LOGGER.info("Start - addCountry");
        return country;
    }


}
