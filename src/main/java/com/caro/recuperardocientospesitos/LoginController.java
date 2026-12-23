package com.caro.recuperardocientospesitos;

import java.time.Instant;

import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private final JwtEncoder creador;

    public LoginController(JwtEncoder creador) {
        this.creador = creador;
    }

    // shortcut: usuario fijo admin/admin, usar UserDetailsService y BCrypt cuando haya usuarios reales
    @PostMapping("/login")
    public ResponseEntity<String> iniciarSesion(@RequestParam String usuario, @RequestParam String contrasena) {
        if (!usuario.equals("admin") || !contrasena.equals("admin")) {
            return ResponseEntity.status(401).body("Usuario o contrasena incorrectos");
        }
        JwtClaimsSet datos = JwtClaimsSet.builder()
                .subject(usuario)
                .expiresAt(Instant.now().plusSeconds(3600))
                .build();
        return ResponseEntity.ok(creador.encode(JwtEncoderParameters.from(datos)).getTokenValue());
    }
}
