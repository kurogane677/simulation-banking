package com.simulation.banking.utilities.jwt;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class JWTUtil {

    @Value("${app.jwt.secret.key}")
    private String jwtSecret;
    
    @Value("${app.jwt.issuer}")
    private String issuer;

    @Value("${app.jwt.expiration.time}")
    private Long expireTimeMs;
    
    private SecretKey getSignKey(){
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    public String generateToken(Authentication authentication){
        UserDetails userPrincipal = (UserDetails) authentication.getPrincipal();
        
        List<String> authorities = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());

        Map<String, Object> claims = new HashMap<>();
        claims.put("authorities", authorities);

        return createToken(claims, userPrincipal.getUsername());
    }

    private String createToken(Map<String, Object> claims, String subject){
        Date issuedAt = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(issuedAt);
        calendar.add(Calendar.HOUR, 1); // Adds 1 hour
        
        // Get the updated date
        Date expiredAt = calendar.getTime();
        // Date expiredAt = issuedAt.(expireTimeMs, ChronoUnit.SECONDS);

        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuedAt(issuedAt)
                .expiration(expiredAt)
                .signWith(getSignKey())
                .compact();
    }

    private <T> T extractTokenPayload(String token, Function<Claims, T> claimResolver, HttpServletRequest request){
        try {
            final Claims claims = extractToken(token);
            return claimResolver.apply(claims);
        } catch (ExpiredJwtException e) {
            request.setAttribute("error_message", "Token expired");
        } catch (JwtException | IllegalArgumentException e) {
            log.warn("JWT invalid: {}", e.getMessage());
            request.setAttribute("error_message", "Invalid Token");
        }
        return null;
    }
    
    private Claims extractToken(String token){
        return Jwts.parser()
                .verifyWith(getSignKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private Boolean isTokenExpired(String token, HttpServletRequest request){
        final Date expiredAt = extractTokenPayload(token, Claims::getExpiration, request);
        return expiredAt.before(new Date());
    }
    

    public String extractUsername(String token, HttpServletRequest request){
        return extractTokenPayload(token, Claims::getSubject, request);
        
    }

    public Boolean verifyToken(String token, HttpServletRequest request){
        return !isTokenExpired(token, request);
    }
}
