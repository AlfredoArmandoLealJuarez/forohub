package com.alura.forohub.controller;

import com.alura.forohub.dto.DatosLogin;
import com.alura.forohub.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public String login(@RequestBody @Valid DatosLogin datos) {

        var authToken = new UsernamePasswordAuthenticationToken(
                datos.login(),
                datos.clave()
        );

        manager.authenticate(authToken);

        return tokenService.generarToken(datos.login());
    }
}
