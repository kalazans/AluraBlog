package com.alura_blog.api.blog.infra.security;

import com.alura_blog.api.blog.model.usuario.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.stereotype.Service;

@Service
public class TokenService {

    public String gerarToken(Usuario usuario){
        try {
            var algoritmo = Algorithm.HMAC256("12345678");
            return JWT.create().withIssuer("APi blogAlura")
                    .withSubject(usuario.getLogin())
                    .sign(algoritmo);
        } catch (JWTCreationException exception){
            throw new RuntimeException("erro ao gerar jsontoken",exception);
        }
    }

    public String getSubject(String tokenJWT){
        try{
            var algoritmo = Algorithm.HMAC256("12345678");
            return JWT.require(algoritmo).withIssuer("APi blogAlura").build().verify(tokenJWT).getSubject();
        }catch (JWTVerificationException exception){
            throw new RuntimeException("token invalido");
        }

    }
}
