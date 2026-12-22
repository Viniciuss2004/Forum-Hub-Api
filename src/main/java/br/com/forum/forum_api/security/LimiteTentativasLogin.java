package br.com.forum.forum_api.security;

import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// Dificulta ataques de força bruta: bloqueia o login por IP após várias falhas. Um login correto
// não zera a contagem, para que o atacante não use a própria conta para liberar novas tentativas
@Component
public class LimiteTentativasLogin {

    private static final int MAXIMO_FALHAS = 5;
    private static final Duration JANELA = Duration.ofMinutes(15);

    private final Map<String, Falhas> falhasPorIp = new ConcurrentHashMap<>();

    public boolean bloqueado(String ip) {
        var falhas = falhasPorIp.get(ip);
        return falhas != null && !falhas.expirou() && falhas.quantidade() >= MAXIMO_FALHAS;
    }

    public void registrarFalha(String ip) {
        falhasPorIp.values().removeIf(Falhas::expirou);
        falhasPorIp.merge(ip, new Falhas(1, Instant.now().plus(JANELA)),
                (atual, nova) -> new Falhas(atual.quantidade() + 1, atual.expiraEm()));
    }

    private record Falhas(int quantidade, Instant expiraEm) {
        boolean expirou() {
            return Instant.now().isAfter(expiraEm);
        }
    }
}
