package com.simulation.banking.auth.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.simulation.banking.auth.models.entities.Users;

import lombok.extern.slf4j.Slf4j;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
@RestController
@RequestMapping("/api/user")
public class UserController {

    @PreAuthorize("hasRole('ROLE_USER')")
    @GetMapping(
        path = "/current",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Object> getCurrentUser(Users user) {
        return ResponseEntity.ok().body("Success!");
    }
    
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping(
        path = "/admin",
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Object> getAdminUser(Users user) {
        return ResponseEntity.ok().body("Success!");
    }
}
