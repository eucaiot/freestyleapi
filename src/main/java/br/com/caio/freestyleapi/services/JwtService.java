package br.com.caio.freestyleapi.services;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Component
public class JwtService {

    private static final String SECRET = "123";

    public String generateToken(Long userId) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(365, ChronoUnit.DAYS);

        return JWT.create()
                .withSubject(String.valueOf(userId))
                .withIssuedAt(Date.from(now))
                .withExpiresAt(Date.from(expiresAt))
                .sign(Algorithm.HMAC256(SECRET));
    }
}

