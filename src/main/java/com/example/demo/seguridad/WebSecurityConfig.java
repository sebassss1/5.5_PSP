package com.example.demo.seguridad;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
public class WebSecurityConfig {

    @Autowired
    JWTAuthorizationFilter jwtAuthorizationFilter;

    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
        http
                .csrf((csrf) -> csrf.disable()) // Crucial para permitir POST
                .authorizeHttpRequests(authz -> authz
                        // 1. Acceso público al login
                        .requestMatchers(HttpMethod.POST, Constans.LOGIN_URL).permitAll()

                        // 2. Acceso compartido (ADMIN y USER) - Solo lectura
                        .requestMatchers(HttpMethod.GET, "/contactos/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_USER")

                        // 3. Acceso restringido (Solo ADMIN) - Escritura, Modificación y Borrado
                        .requestMatchers(HttpMethod.POST, "/contactos/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/contactos/**").hasAuthority("ROLE_ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/contactos/**").hasAuthority("ROLE_ADMIN")

                        // 4. Todo lo demás requiere autenticación
                        .anyRequest().authenticated())

                // Aplicar nuestro filtro personalizado
                .addFilterAfter(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}