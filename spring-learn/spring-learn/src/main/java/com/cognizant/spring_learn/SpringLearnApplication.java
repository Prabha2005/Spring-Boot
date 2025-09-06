package com.cognizant.spring_learn;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import com.cognizant.spring_learn.security.JwtAuthorizationFilter;

@SuppressWarnings("unused")
@SpringBootApplication
@ComponentScan
public class SpringLearnApplication {

    private static final Logger LOGGER = LoggerFactory.getLogger(SpringLearnApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(SpringLearnApplication.class, args);

     /*   SpringLearnApplication app = new SpringLearnApplication();
        app.displayDate();
        app.displayCountry();
        app.displayBeanScopes();
        app.displayCountries();
        */
    }
    
 /*   public void displayDate() {
        LOGGER.info("START");

        ApplicationContext context = new ClassPathXmlApplicationContext("date-format.xml");
        SimpleDateFormat format = context.getBean("dateFormat", SimpleDateFormat.class);
        try {
            Date date = format.parse("31/12/2018");
            LOGGER.debug("Parsed Date: {}", date);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        LOGGER.info("END");
    }


    public void displayCountry() {
        LOGGER.info("START");

        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");
        Country country = context.getBean("country", Country.class);

        LOGGER.debug("Country: {}", country);

        LOGGER.info("END");
    }
    
    public void displayBeanScopes() {
        LOGGER.info("START");

        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");

        Country c1 = context.getBean("country", Country.class);
        Country c2 = context.getBean("country", Country.class);
        LOGGER.debug("Singleton Scope: c1 == c2? {}", c1 == c2);

        Country p1 = context.getBean("country-prototype", Country.class);
        Country p2 = context.getBean("country-prototype", Country.class);
        LOGGER.debug("Prototype Scope: p1 == p2? {}", p1 == p2);

        LOGGER.info("END");
    }
    
    public void displayCountries() {
        LOGGER.info("START");

        ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");
        List<Country> countries = context.getBean("countryList", ArrayList.class);

        for (Country c : countries) {
            LOGGER.debug("Country: {}", c);
        }

        LOGGER.info("END");
    }
    
    */




}
