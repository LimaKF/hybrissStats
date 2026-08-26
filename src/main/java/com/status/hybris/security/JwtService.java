package com.status.hybris.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    // Em produção isso deve vir de uma variável de ambiente — nunca fixo no código
    private final SecretKey chave = Keys.hmacShaKeyFor(
        "chave-secreta-temporaria-troque-isso-em-producao-1234567890".getBytes()
    );

    private final long validadeMs = 1000 * 60 * 60; // 1 hora

    public String gerarToken(String login) {
        return Jwts.builder()
            .subject(login)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + validadeMs))
            .signWith(chave)
            .compact();
    }

    public String extrairLogin(String token) {
        return parseToken(token).getSubject();
    }

    public boolean tokenValido(String token) {
        try {
            return parseToken(token).getExpiration().after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    private Claims parseToken(String token) {
        return Jwts.parser()
            .verifyWith(chave)
            .build()
            .parseSignedClaims(token)
            .getPayload();
    }
}