package com.caro.recuperardocientospesitos;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;

import java.nio.charset.StandardCharsets;

@Configuration
public class Seguridad {

    // shortcut: clave escrita en el codigo, pasarla a variable de entorno antes de publicar
    SecretKey clave = new SecretKeySpec( "mi-clave-secreta-de-al-menos-32-letras".getBytes(), "HmacSHA256");

    @Bean
    SecurityFilterChain reglas(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(rutas -> rutas
                        .requestMatchers("/login").permitAll()
                        .anyRequest().authenticated())
                .oauth2ResourceServer(servidor -> servidor.jwt(Customizer.withDefaults()))
                .build();
    }

    @Bean
    JwtEncoder creador() {
        return NimbusJwtEncoder.withSecretKey(clave).build();
    }

    @Bean
    JwtDecoder verificador() {
        return NimbusJwtDecoder.withSecretKey(clave).build();
    }
}