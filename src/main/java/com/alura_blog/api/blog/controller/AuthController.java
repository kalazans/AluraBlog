package com.alura_blog.api.blog.controller;

import com.alura_blog.api.blog.dto.requisicao.DadosLogin;

import com.alura_blog.api.blog.infra.security.TokenService;
import com.alura_blog.api.blog.model.usuario.Usuario;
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
@RequestMapping("/login")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    TokenService tokenService;

    @PostMapping()
    public ResponseEntity<String> logar(@RequestBody @Valid DadosLogin dadosLogin){
        var token =  new UsernamePasswordAuthenticationToken(dadosLogin.usuario(),dadosLogin.senha());
         var authentication = this.authenticationManager.authenticate(token);
         return ResponseEntity.ok(tokenService.gerarToken((Usuario) authentication.getDetails()));



    }
}
