package com.simulation.banking.utilities.jwt;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JWTUtil {

    @Value("${spring.jwt.secret.key}")
    private String jwtSecret;
    
    @Value("${spring.jwt.issuer}")
    private String issuer;

    public String createToken(String username){
        try {
        } catch (Exception e) {
            // TODO: handle exception
        }
        return "";
    }
}
