package br.com.forum.forum_api.security;

import br.com.forum.forum_api.usuario.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class TokenService {

    private static final String EMISSOR = "API forum.hub";
    private static final Duration VALIDADE = Duration.ofHours(4);
    private static final int TAMANHO_MINIMO_CHAVE = 32;

    private final Algorithm algoritmo;

    public TokenService(@Value("${api.security.token.secret}") String secret) {
        if (secret.length() < TAMANHO_MINIMO_CHAVE) {
            throw new IllegalStateException("JWT_SECRET deve ter pelo menos " + TAMANHO_MINIMO_CHAVE + " caracteres!");
        }
        this.algoritmo = Algorithm.HMAC256(secret);
    }

    public String gerarToken(Usuario usuario) {
        return JWT.create()
                .withIssuer(EMISSOR)
                .withSubject(usuario.getEmail())
                .withExpiresAt(Instant.now().plus(VALIDADE))
                .sign(algoritmo);
    }

    // Lança JWTVerificationException se o token for inválido ou estiver expirado
    public String getSubject(String tokenJWT) {
        return JWT.require(algoritmo)
                .withIssuer(EMISSOR)
                .build()
                .verify(tokenJWT)
                .getSubject();
    }
}
