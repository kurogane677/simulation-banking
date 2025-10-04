package com.simulation.banking.auth.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.simulation.banking.auth.models.requests.LoginRequest;
import com.simulation.banking.auth.models.requests.RegisterRequest;
import com.simulation.banking.auth.models.responses.TokenResponse;
import com.simulation.banking.auth.services.AuthService;
import com.simulation.banking.commons.models.responses.WebResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping(
        path = "/login",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<TokenResponse> loginAuthentication(@RequestBody LoginRequest request) {
        return WebResponse.<TokenResponse>builder().data(authService.loginAuth(request)).message("Login success!").build();
    }

    @PostMapping(
        path = "/register",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public WebResponse<TokenResponse> registerAuthentication(@RequestBody RegisterRequest request) {
        return WebResponse.<TokenResponse>builder().message(authService.registerAuth(request)).build();
    }
    
}
