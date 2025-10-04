package com.simulation.banking.utilities.jwt;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class AuthTokenFilter extends OncePerRequestFilter {

    @Autowired
    private JWTUtil jwtUtils;

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
                
        if (request.getRequestURI().startsWith("/api/auth/")) {
            filterChain.doFilter(request, response); 
            return;
        }

        String jwtToken = parseJWT(request);

        if(jwtToken == null){
            log.info("TOKEN NULL {}");
            request.setAttribute("error_message", "Invalid Token");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }


        String username = jwtUtils.extractUsername(jwtToken, request);
        
        if(username == null){
            log.info("USERNAME NULL {}");
            request.setAttribute("error_message", "Unathorized");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        
        if(!jwtUtils.verifyToken(jwtToken, request) && username.equals(userDetails.getUsername())){
            log.info("TOKEN EXPIRED {}");
            request.setAttribute("error_message", "Token Expired");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        

        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

        SecurityContextHolder.getContext().setAuthentication(authentication);
            
        filterChain.doFilter(request, response);
    }

    private String parseJWT(HttpServletRequest request){
        String headerAuth = request.getHeader("Authorization");

        if(StringUtils.hasText(headerAuth) && headerAuth.startsWith("Bearer ")) return headerAuth.substring(7);

        return null;
    }

}
