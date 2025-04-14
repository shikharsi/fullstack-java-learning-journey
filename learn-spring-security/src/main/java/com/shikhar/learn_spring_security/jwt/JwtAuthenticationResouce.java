package com.shikhar.learn_spring_security.jwt;

import java.time.Instant;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.oauth2.jwt.JwtClaimsSet;

// @RestController
public class JwtAuthenticationResouce {

    JwtEncoder jwtEncoder;

    public JwtAuthenticationResouce(JwtEncoder jwtEncoder){
        this.jwtEncoder=jwtEncoder;
    }

    @PostMapping("/authenticated")
    public JwtRespose authenticate(Authentication authentication){

        return new JwtRespose(createToken(authentication));
    }

    private String createToken(Authentication authentication) {
        var claim=JwtClaimsSet.builder()
            .issuer("self")
            .issuedAt(Instant.now())
            .expiresAt(Instant.now().plusSeconds(60*15))
            .subject(authentication.getName())
            .claim("scope",createScope(authentication))
            .build();

        JwtEncoderParameters parameters=JwtEncoderParameters.from(claim);

        return jwtEncoder.encode(parameters).getTokenValue();
    }

    private String createScope(Authentication authentication) {
        return authentication.getAuthorities().stream()
            .map(a->a.getAuthority())
            .collect(Collectors.joining(" "));
    }
}

record JwtRespose(String token){}