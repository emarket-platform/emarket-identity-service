package com.gmail.alexei28.emarket.identity.service.controller;

import com.gmail.alexei28.emarket.identity.service.dto.request.AuthenticationRequest;
import com.gmail.alexei28.emarket.identity.service.dto.request.RegistrationRequest;
import com.gmail.alexei28.emarket.identity.service.dto.response.AuthenticationResponse;
import com.gmail.alexei28.emarket.identity.service.dto.response.RegistrationResponse;
import com.gmail.alexei28.emarket.identity.service.service.AuthenticationService;
import com.gmail.alexei28.emarket.identity.service.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/v1/identity")
public class IdentityController {

    private final RegistrationService registrationService;
    private final AuthenticationService authenticationService;

    public IdentityController(
            RegistrationService registrationService,
            AuthenticationService authenticationService
    ) {
        this.registrationService = registrationService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/registrations")
    public ResponseEntity<RegistrationResponse> register(
            @Valid @RequestBody RegistrationRequest request
    ) {
        registrationService.register(request);

        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(new RegistrationResponse(
                        "If registration can be completed, you will receive an email with further instructions."
                ));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(
            @Valid @RequestBody AuthenticationRequest request
    ) {
        AuthenticationResponse response =
                authenticationService.authenticate(request);

        return ResponseEntity.ok(response);
    }
}