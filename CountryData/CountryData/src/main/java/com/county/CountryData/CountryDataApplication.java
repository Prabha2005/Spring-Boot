package com.county.CountryData;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ImportResource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.county.CountryData.model.Country;

@SpringBootApplication(scanBasePackages = "com.county.CountryData")
@ImportResource("classpath:country.xml")
@RequestMapping("/countries")
@ComponentScan("com.county.CountryData")
public class CountryDataApplication {

    public static void main(String[] args) {
        SpringApplication.run(CountryDataApplication.class, args);
    }
    @PostMapping
    public Country addCountry(@RequestBody Country country) {
        System.out.println("Inside addCountry");
        return country;
    }

}
