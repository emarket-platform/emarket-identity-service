package com.gmail.alexei28.emarket.identity.service.controller;

import com.gmail.alexei28.emarket.identity.service.dto.request.AuthenticationRequest;
import com.gmail.alexei28.emarket.identity.service.dto.response.AuthenticationResponse;
import com.gmail.alexei28.emarket.identity.service.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


/*
    Identity Service предоставляет внутренний endpoint для BFF.
*/
@RestController
@RequestMapping("/internal/v1/auth")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(
            @Valid @RequestBody AuthenticationRequest request) {
        AuthenticationResponse response = authenticationService.authenticate(request);
        return ResponseEntity.ok(response);
    }
}