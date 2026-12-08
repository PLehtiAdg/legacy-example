package de.lindenapotheke.bestandsauskunft.controller;

import de.lindenapotheke.bestandsauskunft.dto.LoginRequest;
import de.lindenapotheke.bestandsauskunft.dto.LoginResponse;
import de.lindenapotheke.bestandsauskunft.model.Benutzer;
import de.lindenapotheke.bestandsauskunft.repository.BenutzerRepository;
import de.lindenapotheke.bestandsauskunft.security.JwtTokenUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private static final Logger LOG = LoggerFactory.getLogger(LoginController.class);

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private BenutzerRepository benutzerRepository;

    @PostMapping("/api/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getBenutzername(), request.getPasswort()));
        } catch (AuthenticationException e) {
            LOG.info("Login fehlgeschlagen fuer {}: {}", request.getBenutzername(), e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }

        Benutzer benutzer = benutzerRepository.findByBenutzername(request.getBenutzername());
        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                benutzer.getBenutzername(), benutzer.getPasswort(), java.util.Collections.emptyList());
        String token = jwtTokenUtil.generateToken(userDetails);
        return ResponseEntity.ok(new LoginResponse(token, benutzer.getName()));
    }
}
