package com.caro.recuperardocientospesitos;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaCotroller {
    @GetMapping("/saludo")
    public String holaMundo(Authentication usuario) {
        return "Hola mundo, " + usuario.getName();
    }
}
