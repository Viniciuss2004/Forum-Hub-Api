package br.com.forum.forum_api.security;

import br.com.forum.forum_api.usuario.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class TokenServiceTest {

    private static final String CHAVE = "chave-de-teste-com-mais-de-32-caracteres";

    private final TokenService service = new TokenService(CHAVE);
    private final Usuario ana = new Usuario(1L, "Ana", "ana@forum.dev", "hash");

    @Test
    void deveGerarTokenComOEmailDoUsuario() {
        assertEquals("ana@forum.dev", service.getSubject(service.gerarToken(ana)));
    }

    @Test
    void deveRecusarTokenAssinadoComOutraChave() {
        var token = new TokenService("outra-chave-de-teste-com-mais-de-32-caracteres").gerarToken(ana);
        assertThrows(JWTVerificationException.class, () -> service.getSubject(token));
    }

    @Test
    void deveRecusarTokenExpirado() {
        var token = JWT.create().withIssuer("API forum.hub").withSubject("ana@forum.dev")
                .withExpiresAt(Instant.now().minusSeconds(60)).sign(Algorithm.HMAC256(CHAVE));
        assertThrows(JWTVerificationException.class, () -> service.getSubject(token));
    }

    @Test
    void deveRecusarTokenSemAssinatura() {
        var token = JWT.create().withIssuer("API forum.hub").withSubject("ana@forum.dev").sign(Algorithm.none());
        assertThrows(JWTVerificationException.class, () -> service.getSubject(token));
    }

    @Test
    void naoDeveAceitarChaveCurta() {
        assertThrows(IllegalStateException.class, () -> new TokenService("12345678"));
    }
}
