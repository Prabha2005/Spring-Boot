package com.cognizant.spring_learn.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;


@RestController
public class AuthenticationController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationController.class);
/*
    @GetMapping("/authenticate")
    public Map<String, String> authenticate(@RequestHeader("Authorization") String authHeader) {
        LOGGER.info("Start /authenticate");
        LOGGER.debug("Authorization header: {}", authHeader);
        
        String user = getUser(authHeader); // ← extract username
        LOGGER.debug("Decoded user: {}", user);

        Map<String, String> map = new HashMap<>();
        map.put("token", ""); // next hands-on will generate token
        return map;
    }
    */
    @GetMapping("/authenticate")
    public Map<String, String> authenticate(@RequestHeader("Authorization") String authHeader) {
        String user = getUser(authHeader); // already decoded earlier
        String token = generateJwt(user);  // now generate token

        Map<String, String> map = new HashMap<>();
        map.put("token", token);
        return map;
    }

    
      

    
    private String getUser(String authHeader) {
        // Remove "Basic " prefix
        String base64Credentials = authHeader.substring("Basic ".length());

        // Decode base64 to "user:pwd"
        byte[] decodedBytes = Base64.getDecoder().decode(base64Credentials);
        String decodedString = new String(decodedBytes);

        // Extract username before colon
        return decodedString.split(":")[0];
    }
    
    private String generateJwt(String user) {
        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

        return Jwts.builder()
                .setSubject(user)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 20 * 60 * 1000)) // 20 mins
                .signWith(key)
                .compact();
    }
    
    
}
