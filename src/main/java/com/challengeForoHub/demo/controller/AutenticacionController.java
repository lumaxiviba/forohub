package com.challengeForoHub.demo.controller;

import com.challengeForoHub.demo.domain.usuario.DatosAutenticacion;
import com.challengeForoHub.demo.domain.usuario.Usuario;
import com.challengeForoHub.demo.infra.security.DatosTokenJWT;
import com.challengeForoHub.demo.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/autenticacion")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    /**
     * Endpoint para autenticar al usuario y devolver un token JWT
     */
    @PostMapping
    public ResponseEntity iniciarSesion(@RequestBody @Valid DatosAutenticacion datos) {
        // Autenticamos al usuario con Spring Security
        var autenticacion = manager.authenticate(
                new UsernamePasswordAuthenticationToken(datos.login(), datos.contrasena())
        );

        // Generamos el token JWT usando el servicio
        var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());

        // Devolvemos el token en la respuesta
        return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }
}