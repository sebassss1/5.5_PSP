package com.example.demo.seguridad;

import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;

public class Constans {
    public static final String LOGIN_URL = "/login";
    public static final String HEADER_AUTHORIZACION_KEY = "token";
    public static final String TOKEN_BEARER_PREFIX = "Bearer ";

    // Clave de 64 caracteres exactos para evitar errores de tamaño con HS512
    public static final String SUPER_SECRET_KEY = "esta_es_una_clave_secreta_muy_larga_y_segura_para_jwt_12345678901234";
    public static final long TOKEN_EXPIRATION_TIME = 864_000_000;

    public static Key getSigningKey(String secret) {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}