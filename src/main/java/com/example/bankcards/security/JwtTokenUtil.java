package com.example.bankcards.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.Claim;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class JwtTokenUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    public JwtTokenUtil() {
    }

    private Algorithm getAlgorithm() {
        return Algorithm.HMAC256(secret.getBytes());
    }

    /**
     * Генерация токена (аналог generateToken в jjwt)
     */
    public String generateToken(UserDetails userDetails) {
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        return JWT.create()
                .withSubject(userDetails.getUsername())
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + expiration))
                .withClaim("roles", roles)  // Кастомный claim
                .sign(getAlgorithm());
    }

    /**
     * Валидация токена (аналог validateToken)
     */
    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            DecodedJWT decodedJWT = verifyToken(token);
            String username = decodedJWT.getSubject();
            return username.equals(userDetails.getUsername()) && !isTokenExpired(decodedJWT);
        } catch (JWTVerificationException e) {
            return false;
        }
    }

    /**
     * Извлечение username (аналог extractUsername)
     */
    public String extractUsername(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getSubject();
    }

    /**
     * Извлечение expiration date (аналог extractExpiration)
     */
    public Date extractExpiration(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getExpiresAt();
    }

    /**
     * Извлечение всех claims (аналог extractAllClaims)
     */
    public DecodedJWT extractAllClaims(String token) {
        return verifyToken(token);
    }

    /**
     * Извлечение кастомного claim
     */
    public List<String> extractRoles(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        Claim rolesClaim = decodedJWT.getClaim("roles");

        if (rolesClaim.isNull()) {
            return Collections.emptyList();
        }

        return rolesClaim.asList(String.class);
    }

    /**
     * Проверка истечения срока (аналог isTokenExpired)
     */
    public boolean isTokenExpired(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getExpiresAt().before(new Date());
    }

    private boolean isTokenExpired(DecodedJWT decodedJWT) {
        return decodedJWT.getExpiresAt().before(new Date());
    }

    /**
     * Верификация токена (парсинг + проверка подписи)
     */
    private DecodedJWT verifyToken(String token) {
        JWTVerifier verifier = JWT.require(getAlgorithm()).build();
        return verifier.verify(token);  // Проверяет подпись и срок действия
    }

    /**
     * Универсальный метод извлечения claim (аналог extractClaim)
     */
    public <T> T extractClaim(String token, Function<DecodedJWT, T> claimsResolver) {
        DecodedJWT decodedJWT = verifyToken(token);
        return claimsResolver.apply(decodedJWT);
    }

    /**
     * Получение конкретного claim по имени
     */
    public Claim getClaim(String token, String claimName) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getClaim(claimName);
    }

    /**
     * Получение всех claims как Map
     */
    public Map<String, Claim> getAllClaimsAsMap(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getClaims();
    }

    /**
     * Генерация токена с дополнительными claims
     */
    public String generateTokenWithClaims(String username, Map<String, Object> additionalClaims) {
        JWT.create()
                .withSubject(username)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + expiration))
                .withClaim("username", username);

        // Динамическое добавление claims
        com.auth0.jwt.JWTCreator.Builder jwtBuilder = JWT.create()
                .withSubject(username)
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + expiration));

        // Добавляем все кастомные claims
        for (Map.Entry<String, Object> entry : additionalClaims.entrySet()) {
            Object value = entry.getValue();

            if (value instanceof String) {
                jwtBuilder.withClaim(entry.getKey(), (String) value);
            } else if (value instanceof Integer) {
                jwtBuilder.withClaim(entry.getKey(), (Integer) value);
            } else if (value instanceof Long) {
                jwtBuilder.withClaim(entry.getKey(), (Long) value);
            } else if (value instanceof Double) {
                jwtBuilder.withClaim(entry.getKey(), (Double) value);
            } else if (value instanceof Boolean) {
                jwtBuilder.withClaim(entry.getKey(), (Boolean) value);
            } else if (value instanceof Date) {
                jwtBuilder.withClaim(entry.getKey(), (Date) value);
            } else if (value instanceof String[]) {
                jwtBuilder.withArrayClaim(entry.getKey(), (String[]) value);
            } else if (value instanceof List) {
                // Предполагаем, что List<String>
                List<?> list = (List<?>) value;
                if (!list.isEmpty() && list.get(0) instanceof String) {
                    jwtBuilder.withClaim(entry.getKey(), (List<String>) value);
                }
            }
        }

        return jwtBuilder.sign(getAlgorithm());
    }

    /**
     * Проверка наличия конкретной роли
     */
    public boolean hasRole(String token, String role) {
        List<String> roles = extractRoles(token);
        return roles.contains(role);
    }

    /**
     * Получение issuer
     */
    public String getIssuer(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getIssuer();
    }

    /**
     * Получение времени создания токена
     */
    public Date getIssuedAt(String token) {
        DecodedJWT decodedJWT = verifyToken(token);
        return decodedJWT.getIssuedAt();
    }
}