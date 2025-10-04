package com.simulation.banking.auth.services;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.simulation.banking.auth.models.entities.JwtMetadatas;
import com.simulation.banking.auth.models.entities.Users;
import com.simulation.banking.auth.models.requests.LoginRequest;
import com.simulation.banking.auth.models.requests.RegisterRequest;
import com.simulation.banking.auth.models.responses.TokenResponse;
import com.simulation.banking.auth.repositories.JwtRepository;
import com.simulation.banking.auth.repositories.UserRepository;
import com.simulation.banking.commons.utils.ValidationService;
import com.simulation.banking.utilities.jwt.JWTUtil;

@Service
public class AuthService {

    @Autowired
    private JwtRepository jwtRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ValidationService validationService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JWTUtil jwtUtil;

    @Transactional
    public TokenResponse loginAuth(LoginRequest request){
        validationService.validate(request);
        
        Users user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if(!BCrypt.checkpw(request.getPassword(), user.getPassword())) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Username or password wrong");
        
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtUtil.generateToken(authentication);

        JwtMetadatas jwtMetadata = new JwtMetadatas();
        jwtMetadata.setToken(token);
        jwtMetadata.setRevoked(false);
        jwtMetadata.setTokenType("ACCESS");
        jwtMetadata.setExpiredAt(Instant.now().plusSeconds(3600000L));
        jwtMetadata.setUser(user);
        
        jwtRepository.save(jwtMetadata);
        return TokenResponse.builder().accessToken(token).build();
    }
    
    @Transactional
    public String registerAuth(RegisterRequest request){
        validationService.validate(request);
        
        if(userRepository.existsByUsername(request.getUsername()) || userRepository.existsByEmail(request.getEmail())) throw new ResponseStatusException(HttpStatus.CONFLICT, "Username or email already registered!");

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());

        userRepository.save(user);
        return "Register Success!";
    }
}
